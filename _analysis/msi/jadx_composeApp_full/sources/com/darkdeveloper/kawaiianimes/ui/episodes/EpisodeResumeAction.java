package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EpisodeNavigationPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/episodes/EpisodeResumeAction;", "", "episode", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "label", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;Ljava/lang/String;)V", "getEpisode", "()Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class EpisodeResumeAction {
    private final Episode episode;
    private final String label;

    @JvmField
    private static int $stable;

    private Episode component1() {
        return this.episode;
    }

    private String component2() {
        return this.label;
    }

    private static EpisodeResumeAction copy(Episode episode, String label) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(label, "label");
        return new EpisodeResumeAction(episode, label);
    }

    public final String toString() {
        return "EpisodeResumeAction(episode=" + this.episode + ", label=" + this.label + ")";
    }

    public final int hashCode() {
        return (this.episode.hashCode() * 31) + this.label.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeResumeAction)) {
            return false;
        }
        EpisodeResumeAction episodeResumeAction = (EpisodeResumeAction) other;
        return Intrinsics.areEqual(this.episode, episodeResumeAction.episode) && Intrinsics.areEqual(this.label, episodeResumeAction.label);
    }

    static {
        int i = Episode.$stable;
    }

    public EpisodeResumeAction(Episode episode, String label) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(label, "label");
        this.episode = episode;
        this.label = label;
    }

    public final Episode getEpisode() {
        return this.episode;
    }

    public final String getLabel() {
        return this.label;
    }

    private static /* synthetic */ EpisodeResumeAction copy$default$6bf149bc(EpisodeResumeAction episodeResumeAction, Episode episode, String str, int i) {
        if ((i & 1) != 0) {
            episode = episodeResumeAction.episode;
        }
        if ((i & 2) != 0) {
            str = episodeResumeAction.label;
        }
        Episode episode2 = episode;
        String str2 = str;
        Intrinsics.checkNotNullParameter(episode2, "episode");
        Intrinsics.checkNotNullParameter(str2, "label");
        return new EpisodeResumeAction(episode2, str2);
    }
}
