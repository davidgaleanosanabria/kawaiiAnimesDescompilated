/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey;
import com.darkdeveloper.kawaiianimes.utils.LanguageMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u00a8\u0006\u0006"}, d2={"downloadedPlaybackDestination", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "episode", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "isVipAccount", "", "KawaiiAnimesKMP:composeApp"})
public final class DownloadedPlaybackKt {
    /*
     * WARNING - void declaration
     */
    public static final PlayerKey downloadedPlaybackDestination(DownloadedEpisode episode, boolean isVipAccount) {
        DownloadedEpisode downloadedEpisode;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)episode, (String)"episode");
        if (var1_1 == false) {
            return null;
        }
        return new PlayerKey(episode.getAnimeId(), episode.getEpisodeNumber(), LanguageMapper.toNavCode(episode.getLanguage()), downloadedEpisode.getLocalPath());
    }
}

