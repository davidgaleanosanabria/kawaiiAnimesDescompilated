/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;", "", "episode", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "label", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/lang/String;)V", "getEpisode", "()Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class EpisodeResumeAction {
    private final Episode episode;
    private final String label;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public EpisodeResumeAction(Episode episode, String label) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        this.episode = var1_1;
        this.label = var2_2;
    }

    public final Episode getEpisode() {
        return this.episode;
    }

    public final String getLabel() {
        return this.label;
    }

    private Episode component1() {
        return this.episode;
    }

    private String component2() {
        return this.label;
    }

    /*
     * WARNING - void declaration
     */
    private static EpisodeResumeAction copy(Episode episode, String label) {
        void var1_1;
        Episode episode2;
        Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
        Intrinsics.checkNotNullParameter((Object)label, (String)"label");
        return new EpisodeResumeAction(episode2, (String)var1_1);
    }

    private static /* synthetic */ EpisodeResumeAction copy$default$6bf149bc(EpisodeResumeAction object, Episode object2, String string2, int n) {
        if ((n & 1) != 0) {
            object2 = ((EpisodeResumeAction)object).episode;
        }
        if ((n & 2) != 0) {
            string2 = ((EpisodeResumeAction)object).label;
        }
        Episode episode = object2;
        object2 = string2;
        object = episode;
        Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"label");
        return new EpisodeResumeAction((Episode)object, (String)object2);
    }

    public final String toString() {
        return "EpisodeResumeAction(episode=" + this.episode + ", label=" + this.label + ")";
    }

    public final int hashCode() {
        int n = this.episode.hashCode();
        n = n * 31 + this.label.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        EpisodeResumeAction episodeResumeAction;
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeResumeAction)) {
            return false;
        }
        episodeResumeAction = episodeResumeAction;
        if (!Intrinsics.areEqual((Object)this.episode, (Object)episodeResumeAction.episode)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.label, (Object)episodeResumeAction.label);
    }
}

