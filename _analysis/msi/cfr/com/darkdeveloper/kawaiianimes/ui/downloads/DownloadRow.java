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
 */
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\n\u000b\fR\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f\u00a8\u0006\u0010\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "", "key", "", "getKey", "()Ljava/lang/String;", "selectable", "", "getSelectable", "()Z", "Section", "Anime", "Episode", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Episode;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Section;", "KawaiiAnimesKMP:composeApp"})
public sealed interface DownloadRow {
    public String getKey();

    default public boolean getSelectable() {
        return true;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\t\u0010#\u001a\u00020\u000bH\u00c6\u0003JC\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0014\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010'H\u00d6\u0083\u0004J\n\u0010(\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010)\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0019\u001a\u00020\u001a8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\b8F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0014\u00ca\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006*"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "animeId", "", "name", "", "poster", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "collapsed", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getAnimeId", "()I", "getName", "()Ljava/lang/String;", "getPoster", "getEpisodes", "()Ljava/util/List;", "getCollapsed", "()Z", "key", "getKey", "bytes", "", "getBytes", "()J", "languages", "getLanguages", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    @SourceDebugExtension(value={"SMAP\nDownloadsLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n1#2:248\n1745#3:249\n1820#3,3:250\n*S KotlinDebug\n*F\n+ 1 DownloadsLogic.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Anime\n*L\n133#1:249\n133#1:250,3\n*E\n"})
    public static final class Anime
    implements DownloadRow {
        private final int animeId;
        private final String name;
        private final String poster;
        private final List<DownloadedEpisode> episodes;
        private final boolean collapsed;
        @JvmField
        public static final int $stable = 8;

        /*
         * WARNING - void declaration
         */
        public Anime(int animeId, String name, String poster, List<DownloadedEpisode> episodes, boolean collapsed) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
            this.animeId = var1_1;
            this.name = var2_2;
            this.poster = var3_3;
            this.episodes = episodes;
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

        @Override
        public final String getKey() {
            return "anime-" + this.animeId;
        }

        public final long getBytes() {
            Object object = this.episodes;
            long l = 0L;
            object = object.iterator();
            while (object.hasNext()) {
                Object e = object.next();
                DownloadedEpisode downloadedEpisode = (DownloadedEpisode)e;
                long l2 = l;
                long l3 = downloadedEpisode.getTotalBytes();
                l = l2 + l3;
            }
            return l;
        }

        /*
         * WARNING - void declaration
         */
        public final List<String> getLanguages() {
            void var1_1;
            Iterable $this$map$iv = this.episodes;
            Object object = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            object = object.iterator();
            while (object.hasNext()) {
                void var3_3;
                Object item$iv$iv = object.next();
                item$iv$iv = (DownloadedEpisode)item$iv$iv;
                Collection collection = destination$iv$iv;
                collection.add(var3_3.getLanguageName());
            }
            return CollectionsKt.sorted((Iterable)CollectionsKt.distinct((Iterable)((List)var1_1)));
        }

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

        /*
         * WARNING - void declaration
         */
        private static Anime copy(int animeId, String name, String poster, List<DownloadedEpisode> episodes, boolean collapsed) {
            void var3_3;
            void var2_2;
            void var1_1;
            int n;
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
            return new Anime(n, (String)var1_1, (String)var2_2, (List<DownloadedEpisode>)var3_3, collapsed);
        }

        private static /* synthetic */ Anime copy$default$786237e8(Anime anime, int n, String string2, String object, List list, boolean bl, int n2) {
            if ((n2 & 1) != 0) {
                n = anime.animeId;
            }
            if ((n2 & 2) != 0) {
                string2 = anime.name;
            }
            if ((n2 & 4) != 0) {
                object = anime.poster;
            }
            if ((n2 & 8) != 0) {
                list = anime.episodes;
            }
            if ((n2 & 0x10) != 0) {
                bl = anime.collapsed;
            }
            String string3 = string2;
            String string4 = object;
            boolean bl2 = bl;
            object = list;
            string2 = string4;
            String string5 = string3;
            int n3 = n;
            Intrinsics.checkNotNullParameter((Object)string5, (String)"name");
            Intrinsics.checkNotNullParameter((Object)object, (String)"episodes");
            return new Anime(n3, string5, string2, (List<DownloadedEpisode>)object, bl2);
        }

        public final String toString() {
            return "Anime(animeId=" + this.animeId + ", name=" + this.name + ", poster=" + this.poster + ", episodes=" + this.episodes + ", collapsed=" + this.collapsed + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.animeId);
            n = n * 31 + this.name.hashCode();
            n = n * 31 + (this.poster == null ? 0 : this.poster.hashCode());
            n = n * 31 + ((Object)this.episodes).hashCode();
            n = n * 31 + Boolean.hashCode(this.collapsed);
            return n;
        }

        public final boolean equals(Object other) {
            Anime anime;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Anime)) {
                return false;
            }
            anime = anime;
            if (this.animeId != anime.animeId) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.name, (Object)anime.name)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.poster, (Object)anime.poster)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.episodes, anime.episodes)) {
                return false;
            }
            return this.collapsed == anime.collapsed;
        }
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        @Deprecated
        private static boolean getSelectable(DownloadRow $this) {
            return $this.getSelectable();
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\rH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Episode;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "download", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "showAnime", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;Z)V", "getDownload", "()Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "getShowAnime", "()Z", "key", "", "getKey", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class Episode
    implements DownloadRow {
        private final DownloadedEpisode download;
        private final boolean showAnime;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Episode(DownloadedEpisode download2, boolean showAnime) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)download2, (String)"download");
            this.download = var1_1;
            this.showAnime = var2_2;
        }

        public /* synthetic */ Episode(DownloadedEpisode downloadedEpisode, boolean bl, int n) {
            this(downloadedEpisode, false);
        }

        public final DownloadedEpisode getDownload() {
            return this.download;
        }

        public final boolean getShowAnime() {
            return this.showAnime;
        }

        @Override
        public final String getKey() {
            return "episode-" + this.download.getId();
        }

        private DownloadedEpisode component1() {
            return this.download;
        }

        private boolean component2() {
            return this.showAnime;
        }

        /*
         * WARNING - void declaration
         */
        private static Episode copy(DownloadedEpisode download2, boolean showAnime) {
            void var1_1;
            DownloadedEpisode downloadedEpisode;
            Intrinsics.checkNotNullParameter((Object)download2, (String)"download");
            return new Episode(downloadedEpisode, (boolean)var1_1);
        }

        private static /* synthetic */ Episode copy$default$32c19f19(Episode object, DownloadedEpisode downloadedEpisode, boolean bl, int n) {
            if ((n & 1) != 0) {
                downloadedEpisode = ((Episode)object).download;
            }
            if ((n & 2) != 0) {
                bl = ((Episode)object).showAnime;
            }
            boolean bl2 = bl;
            object = downloadedEpisode;
            Intrinsics.checkNotNullParameter((Object)object, (String)"download");
            return new Episode((DownloadedEpisode)object, bl2);
        }

        public final String toString() {
            return "Episode(download=" + this.download + ", showAnime=" + this.showAnime + ")";
        }

        public final int hashCode() {
            int n = this.download.hashCode();
            n = n * 31 + Boolean.hashCode(this.showAnime);
            return n;
        }

        public final boolean equals(Object other) {
            Episode episode;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Episode)) {
                return false;
            }
            episode = episode;
            if (!Intrinsics.areEqual((Object)this.download, (Object)episode.download)) {
                return false;
            }
            return this.showAnime == episode.showAnime;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0006H\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow$Section;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadRow;", "id", "", "title", "count", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getTitle", "getCount", "()I", "key", "getKey", "selectable", "", "getSelectable", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Section
    implements DownloadRow {
        private final String id;
        private final String title;
        private final int count;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Section(String id, String title, int count) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            this.id = var1_1;
            this.title = var2_2;
            this.count = var3_3;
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

        @Override
        public final String getKey() {
            return "section-" + this.id;
        }

        @Override
        public final boolean getSelectable() {
            return false;
        }

        private String component1() {
            return this.id;
        }

        private String component2() {
            return this.title;
        }

        private int component3() {
            return this.count;
        }

        /*
         * WARNING - void declaration
         */
        private static Section copy(String id, String title, int count) {
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)title, (String)"title");
            return new Section(string2, (String)var1_1, (int)var2_2);
        }

        private static /* synthetic */ Section copy$default$5af699c9(Section object, String string2, String string3, int n, int n2) {
            if ((n2 & 1) != 0) {
                string2 = ((Section)object).id;
            }
            if ((n2 & 2) != 0) {
                string3 = ((Section)object).title;
            }
            if ((n2 & 4) != 0) {
                n = ((Section)object).count;
            }
            String string4 = string2;
            int n3 = n;
            string2 = string3;
            object = string4;
            Intrinsics.checkNotNullParameter((Object)string4, (String)"id");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"title");
            return new Section((String)object, string2, n3);
        }

        public final String toString() {
            return "Section(id=" + this.id + ", title=" + this.title + ", count=" + this.count + ")";
        }

        public final int hashCode() {
            int n = this.id.hashCode();
            n = n * 31 + this.title.hashCode();
            n = n * 31 + Integer.hashCode(this.count);
            return n;
        }

        public final boolean equals(Object other) {
            Section section;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Section)) {
                return false;
            }
            section = section;
            if (!Intrinsics.areEqual((Object)this.id, (Object)section.id)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.title, (Object)section.title)) {
                return false;
            }
            return this.count == section.count;
        }
    }
}

