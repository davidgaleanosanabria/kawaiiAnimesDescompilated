package com.darkdeveloper.kawaiianimes.ui.navigation;

import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.utils.LanguageMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadedPlayback.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/DownloadedPlaybackKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"downloadedPlaybackDestination", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "episode", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "isVipAccount", "", "KawaiiAnimesKMP:composeApp"})
public final class DownloadedPlaybackKt {
    public static final PlayerKey downloadedPlaybackDestination(DownloadedEpisode episode, boolean isVipAccount) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        if (!isVipAccount) {
            return null;
        }
        int animeId = episode.getAnimeId();
        int episodeNumber = episode.getEpisodeNumber();
        LanguageMapper languageMapper = LanguageMapper.INSTANCE;
        return new PlayerKey(animeId, episodeNumber, LanguageMapper.toNavCode(episode.getLanguage()), episode.getLocalPath());
    }
}
