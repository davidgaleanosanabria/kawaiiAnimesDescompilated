package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DownloadsLogic.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\n\u000b\fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "", "key", "", "getKey", "()Ljava/lang/String;", "selectable", "", "getSelectable", "()Z", "Section", "Anime", "Episode", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Episode;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Section;", "KawaiiAnimesKMP:composeApp"})
public interface DownloadRow {
    String getKey();

    /* JADX INFO: compiled from: DownloadsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        private static boolean getSelectable(DownloadRow $this) {
            return $this.getSelectable();
        }
    }

    default boolean getSelectable() {
        return true;
    }

    /* JADX INFO: compiled from: DownloadsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Section.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Section;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "id", "", "title", "count", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getTitle", "getCount", "()I", "key", "getKey", "selectable", "", "getSelectable", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Section implements DownloadRow {
        private final String id;
        private final String title;
        private final int count;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.id;
        }

        private String component2() {
            return this.title;
        }

        private int component3() {
            return this.count;
        }

        private static Section copy(String id, String title, int count) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            return new Section(id, title, count);
        }

        public final String toString() {
            return "Section(id=" + this.id + ", title=" + this.title + ", count=" + this.count + ")";
        }

        public final int hashCode() {
            return (((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.count);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.areEqual(this.id, section.id) && Intrinsics.areEqual(this.title, section.title) && this.count == section.count;
        }

        public Section(String id, String title, int count) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            this.id = id;
            this.title = title;
            this.count = count;
        }

        private String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getCount() {
            return this.count;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRow
        public final String getKey() {
            return "section-" + this.id;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRow
        public final boolean getSelectable() {
            return false;
        }

        private static /* synthetic */ Section copy$default$5af699c9(Section section, String str, String str2, int i, int i2) {
            if ((i2 & 1) != 0) {
                str = section.id;
            }
            if ((i2 & 2) != 0) {
                str2 = section.title;
            }
            if ((i2 & 4) != 0) {
                i = section.count;
            }
            String str3 = str;
            String str4 = str2;
            Intrinsics.checkNotNullParameter(str3, "id");
            Intrinsics.checkNotNullParameter(str4, "title");
            return new Section(str3, str4, i);
        }
    }

    /* JADX INFO: compiled from: DownloadsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003JC\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0014Ê\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0000¨\u0006*"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "animeId", "", "name", "", "poster", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "collapsed", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getAnimeId", "()I", "getName", "()Ljava/lang/String;", "getPoster", "getEpisodes", "()Ljava/util/List;", "getCollapsed", "()Z", "key", "getKey", "bytes", "", "getBytes", "()J", "languages", "getLanguages", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @SourceDebugExtension({"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n1#2:248\n1745#3:249\n1820#3,3:250\n*S KotlinDebug\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime\n*L\n133#1:249\n133#1:250,3\n*E\n"})
    public static final /* data */ class Anime implements DownloadRow {
        private final int animeId;
        private final String name;
        private final String poster;
        private final List<DownloadedEpisode> episodes;
        private final boolean collapsed;

        @JvmField
        public static final int $stable = 8;

        private int component1() {
            return this.animeId;
        }

        private String component2() {
            return this.name;
        }

        private String component3() {
            return this.poster;
        }

        private List<DownloadedEpisode> component4() {
            return this.episodes;
        }

        private boolean component5() {
            return this.collapsed;
        }

        private static Anime copy(int animeId, String name, String poster, List<DownloadedEpisode> episodes, boolean collapsed) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(episodes, "episodes");
            return new Anime(animeId, name, poster, episodes, collapsed);
        }

        public final String toString() {
            return "Anime(animeId=" + this.animeId + ", name=" + this.name + ", poster=" + this.poster + ", episodes=" + this.episodes + ", collapsed=" + this.collapsed + ")";
        }

        public final int hashCode() {
            return (((((((Integer.hashCode(this.animeId) * 31) + this.name.hashCode()) * 31) + (this.poster == null ? 0 : this.poster.hashCode())) * 31) + this.episodes.hashCode()) * 31) + Boolean.hashCode(this.collapsed);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Anime)) {
                return false;
            }
            Anime anime = (Anime) other;
            return this.animeId == anime.animeId && Intrinsics.areEqual(this.name, anime.name) && Intrinsics.areEqual(this.poster, anime.poster) && Intrinsics.areEqual(this.episodes, anime.episodes) && this.collapsed == anime.collapsed;
        }

        public Anime(int animeId, String name, String poster, List<DownloadedEpisode> list, boolean collapsed) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(list, "episodes");
            this.animeId = animeId;
            this.name = name;
            this.poster = poster;
            this.episodes = list;
            this.collapsed = collapsed;
        }

        public final int getAnimeId() {
            return this.animeId;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPoster() {
            return this.poster;
        }

        public final List<DownloadedEpisode> getEpisodes() {
            return this.episodes;
        }

        public final boolean getCollapsed() {
            return this.collapsed;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRow
        public final /* bridge */ boolean getSelectable() {
            return super.getSelectable();
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRow
        public final String getKey() {
            return "anime-" + this.animeId;
        }

        public final long getBytes() {
            long totalBytes = 0;
            for (DownloadedEpisode it : this.episodes) {
                totalBytes += it.getTotalBytes();
            }
            return totalBytes;
        }

        public final List<String> getLanguages() {
            Iterable $this$map$iv = this.episodes;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                DownloadedEpisode it = (DownloadedEpisode) item$iv$iv;
                destination$iv$iv.add(it.getLanguageName());
            }
            return CollectionsKt.sorted(CollectionsKt.distinct((List) destination$iv$iv));
        }

        private static /* synthetic */ Anime copy$default$786237e8(Anime anime, int i, String str, String str2, List list, boolean z, int i2) {
            if ((i2 & 1) != 0) {
                i = anime.animeId;
            }
            if ((i2 & 2) != 0) {
                str = anime.name;
            }
            if ((i2 & 4) != 0) {
                str2 = anime.poster;
            }
            if ((i2 & 8) != 0) {
                list = anime.episodes;
            }
            if ((i2 & 16) != 0) {
                z = anime.collapsed;
            }
            String str3 = str;
            List list2 = list;
            Intrinsics.checkNotNullParameter(str3, "name");
            Intrinsics.checkNotNullParameter(list2, "episodes");
            return new Anime(i, str3, str2, list2, z);
        }
    }

    /* JADX INFO: compiled from: DownloadsLogic.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Episode.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\rHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Episode;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "download", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "showAnime", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;Z)V", "getDownload", "()Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "getShowAnime", "()Z", "key", "", "getKey", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Episode implements DownloadRow {
        private final DownloadedEpisode download;
        private final boolean showAnime;

        @JvmField
        private static int $stable;

        private DownloadedEpisode component1() {
            return this.download;
        }

        private boolean component2() {
            return this.showAnime;
        }

        private static Episode copy(DownloadedEpisode download, boolean showAnime) {
            Intrinsics.checkNotNullParameter(download, "download");
            return new Episode(download, showAnime);
        }

        public final String toString() {
            return "Episode(download=" + this.download + ", showAnime=" + this.showAnime + ")";
        }

        public final int hashCode() {
            return (this.download.hashCode() * 31) + Boolean.hashCode(this.showAnime);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Episode)) {
                return false;
            }
            Episode episode = (Episode) other;
            return Intrinsics.areEqual(this.download, episode.download) && this.showAnime == episode.showAnime;
        }

        static {
            int i = DownloadedEpisode.$stable;
        }

        public Episode(DownloadedEpisode download, boolean showAnime) {
            Intrinsics.checkNotNullParameter(download, "download");
            this.download = download;
            this.showAnime = showAnime;
        }

        public /* synthetic */ Episode(DownloadedEpisode downloadedEpisode, boolean z, int i) {
            this(downloadedEpisode, false);
        }

        public final DownloadedEpisode getDownload() {
            return this.download;
        }

        public final boolean getShowAnime() {
            return this.showAnime;
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRow
        public final /* bridge */ boolean getSelectable() {
            return super.getSelectable();
        }

        @Override // com.darkdeveloper.kawaiianimes.ui.downloads.DownloadRow
        public final String getKey() {
            return "episode-" + this.download.getId();
        }

        private static /* synthetic */ Episode copy$default$32c19f19(Episode episode, DownloadedEpisode downloadedEpisode, boolean z, int i) {
            if ((i & 1) != 0) {
                downloadedEpisode = episode.download;
            }
            if ((i & 2) != 0) {
                z = episode.showAnime;
            }
            DownloadedEpisode downloadedEpisode2 = downloadedEpisode;
            Intrinsics.checkNotNullParameter(downloadedEpisode2, "download");
            return new Episode(downloadedEpisode2, z);
        }
    }
}
