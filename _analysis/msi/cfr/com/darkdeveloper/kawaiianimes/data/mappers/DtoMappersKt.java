/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.mappers;

import com.darkdeveloper.kawaiianimes.data.remote.dto.AnimeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.EpisodeDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.PlayerDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.ServerDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.UserDto;
import com.darkdeveloper.kawaiianimes.data.remote.dto.WatchProgressDto;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.Player;
import com.darkdeveloper.kawaiianimes.domain.model.Server;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0000\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u0000\u001a\u00020\u0007*\u00020\b\u001a\n\u0010\u0000\u001a\u00020\t*\u00020\n\u001a\n\u0010\u0000\u001a\u00020\u000b*\u00020\f\u00a8\u0006\r"}, d2={"toDomain", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Episode;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/EpisodeDto;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Player;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/PlayerDto;", "Lcom/darkdeveloper/kawaiianimes/domain/model/Server;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/ServerDto;", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/UserDto;", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/WatchProgressDto;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDtoMappers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DtoMappers.kt\ncom/darkdeveloper/kawaiianimes/data/mappers/DtoMappersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1745#2:94\n1820#2,3:95\n777#2:98\n873#2,2:99\n1801#2,10:101\n2199#2:111\n2200#2:113\n1811#2:114\n1#3:112\n*S KotlinDebug\n*F\n+ 1 DtoMappers.kt\ncom/darkdeveloper/kawaiianimes/data/mappers/DtoMappersKt\n*L\n31#1:94\n31#1:95,3\n31#1:98\n31#1:99,2\n38#1:101,10\n38#1:111\n38#1:113\n38#1:114\n38#1:112\n*E\n"})
public final class DtoMappersKt {
    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public static final Anime toDomain(AnimeDto $this$toDomain) {
        String string2;
        List list;
        String string3;
        Integer n;
        Integer n2;
        int n3;
        String string4;
        double d;
        String string5;
        Object object;
        Object object2;
        Object object3;
        String string6;
        String string7;
        String string8;
        AnimeStatus animeStatus;
        AnimeType animeType;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        Object object4;
        int n4;
        block8: {
            Collection collection;
            String string14;
            String string15;
            AnimeType animeType2;
            AnimeStatus animeStatus2;
            double d2;
            String string16;
            int n5;
            Integer n6;
            Integer n7;
            Object object5;
            int n8;
            block7: {
                block6: {
                    block5: {
                        Collection collection2;
                        String string17;
                        String string18;
                        AnimeType animeType3;
                        AnimeStatus animeStatus3;
                        block4: {
                            block3: {
                                Intrinsics.checkNotNullParameter((Object)$this$toDomain, (String)"<this>");
                                n4 = $this$toDomain.getId();
                                object4 = $this$toDomain.getName();
                                String string9 = $this$toDomain.getNameAlternative();
                                string9 = $this$toDomain.getBanner();
                                string9 = $this$toDomain.getPoster();
                                string9 = $this$toDomain.getOverview();
                                string9 = $this$toDomain.getAired();
                                animeType = AnimeType.Companion.fromString($this$toDomain.getType());
                                animeStatus = AnimeStatus.Companion.fromInt($this$toDomain.getStatus());
                                Object object6 = $this$toDomain.getGenres();
                                if (object6 == null) break block3;
                                String[] stringArray = new String[1];
                                String[] stringArray2 = stringArray;
                                stringArray[0] = ",";
                                if ((object6 = StringsKt.split$default((CharSequence)((CharSequence)object6), (String[])stringArray2, (boolean)false, (int)0, (int)6, null)) == null) break block3;
                                Iterable iterable = (Iterable)object6;
                                AnimeStatus animeStatus4 = animeStatus;
                                AnimeType animeType4 = animeType;
                                string8 = string9;
                                string7 = string10;
                                string6 = string11;
                                String string19 = string12;
                                String string20 = string13;
                                object3 = object4;
                                n8 = n4;
                                Iterable iterable2 = iterable;
                                Collection collection3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
                                for (Object item$iv$iv : iterable2) {
                                    void it;
                                    object5 = (String)object2;
                                    object2 = collection3;
                                    object2.add(((Object)StringsKt.trim((CharSequence)((CharSequence)it))).toString());
                                }
                                object2 = (List)collection3;
                                Iterable iterable3 = (Iterable)object2;
                                animeStatus3 = animeStatus4;
                                animeType3 = animeType4;
                                string18 = string19;
                                string17 = string20;
                                Iterable iterable4 = iterable3;
                                collection2 = new ArrayList();
                                object2 = iterable4.iterator();
                                break block4;
                            }
                            object = CollectionsKt.emptyList();
                            break block5;
                        }
                        while (object2.hasNext()) {
                            Object element$iv$iv = object2.next();
                            String string21 = (String)element$iv$iv;
                            if (!(((CharSequence)string21).length() > 0)) continue;
                            collection2.add(element$iv$iv);
                        }
                        object2 = (List)collection2;
                        n4 = n8;
                        object4 = object3;
                        String string9 = string17;
                        string9 = string18;
                        string9 = string6;
                        string9 = string7;
                        string9 = string8;
                        animeType = animeType3;
                        animeStatus = animeStatus3;
                        object = object2;
                    }
                    string5 = $this$toDomain.getRating();
                    d = $this$toDomain.getVoteAverage();
                    string4 = $this$toDomain.getSeason();
                    Integer n9 = $this$toDomain.getBroadcast();
                    n3 = n9 != null ? n9 : 1;
                    Integer n = $this$toDomain.getPrequel();
                    n = $this$toDomain.getSequel();
                    Object object7 = $this$toDomain.getRelated();
                    if (object7 == null) break block6;
                    String[] stringArray = new String[1];
                    String[] stringArray3 = stringArray;
                    stringArray[0] = ",";
                    if ((object7 = StringsKt.split$default((CharSequence)((CharSequence)object7), (String[])stringArray3, (boolean)false, (int)0, (int)6, null)) == null) break block6;
                    Iterable iterable = (Iterable)object7;
                    n7 = n;
                    n6 = n2;
                    n5 = n3;
                    string16 = string4;
                    d2 = d;
                    string3 = string5;
                    object2 = object;
                    animeStatus2 = animeStatus;
                    animeType2 = animeType;
                    string8 = string9;
                    string7 = string10;
                    string6 = string11;
                    string15 = string12;
                    string14 = string13;
                    object3 = object4;
                    n8 = n4;
                    Iterable iterable5 = iterable;
                    collection = new ArrayList();
                    Iterable iterable6 = iterable5;
                    object5 = iterable6.iterator();
                    break block7;
                }
                list = CollectionsKt.emptyList();
                break block8;
            }
            while (object5.hasNext()) {
                Integer n10;
                Object e;
                Object e2 = e = object5.next();
                String string22 = (String)e;
                if (StringsKt.toIntOrNull((String)((Object)StringsKt.trim((CharSequence)string22)).toString()) == null) continue;
                collection.add(n10);
            }
            List list2 = (List)collection;
            n4 = n8;
            object4 = object3;
            String string9 = string14;
            string9 = string15;
            string9 = string6;
            string9 = string7;
            string9 = string8;
            animeType = animeType2;
            animeStatus = animeStatus2;
            object = object2;
            string5 = string3;
            d = d2;
            string4 = string16;
            n3 = n5;
            Integer n = n6;
            n = n7;
            list = list2;
        }
        string2 = ((AnimeDto)((Object)string2)).getUpdatedAt();
        long l = $this$toDomain.getViews();
        List list3 = list;
        Integer n11 = n;
        object2 = n2;
        int n12 = n3;
        String string23 = string4;
        double d3 = d;
        String string24 = string5;
        object3 = object;
        AnimeStatus animeStatus5 = animeStatus;
        AnimeType animeType5 = animeType;
        string6 = string9;
        string7 = string10;
        string8 = string11;
        String string25 = string12;
        String string26 = string13;
        string3 = object4;
        int n13 = n4;
        return new Anime(n13, string3, string26, string25, string8, string7, string6, animeType5, animeStatus5, (List)object3, string24, d3, string23, n12, (Integer)object2, n11, list3, l, string2, 0, 524288);
    }

    public static final Episode toDomain(EpisodeDto $this$toDomain) {
        EpisodeDto episodeDto;
        Intrinsics.checkNotNullParameter((Object)$this$toDomain, (String)"<this>");
        return new Episode($this$toDomain.getId(), $this$toDomain.getNumber(), $this$toDomain.getAnimeId(), $this$toDomain.getCreatedAt(), false, episodeDto.getUpdatedAt(), 16);
    }

    public static final Player toDomain(PlayerDto $this$toDomain) {
        PlayerDto playerDto;
        Intrinsics.checkNotNullParameter((Object)$this$toDomain, (String)"<this>");
        return new Player($this$toDomain.getId(), $this$toDomain.getLink(), $this$toDomain.getLanguage(), $this$toDomain.getServerId(), $this$toDomain.getEpisodeId(), playerDto.getUpdatedAt());
    }

    public static final Server toDomain(ServerDto $this$toDomain) {
        ServerDto serverDto;
        Intrinsics.checkNotNullParameter((Object)$this$toDomain, (String)"<this>");
        return new Server($this$toDomain.getId(), $this$toDomain.getName(), $this$toDomain.getPosition(), $this$toDomain.getEmbed(), serverDto.getStatus());
    }

    public static final User toDomain(UserDto $this$toDomain) {
        UserDto userDto;
        Intrinsics.checkNotNullParameter((Object)$this$toDomain, (String)"<this>");
        return new User($this$toDomain.getId(), $this$toDomain.getName(), $this$toDomain.getEmail(), $this$toDomain.getAvatar(), $this$toDomain.isPremium(), $this$toDomain.getPointKawaii(), $this$toDomain.getLastAdAt(), userDto.getAppearance().normalized());
    }

    private static WatchProgress toDomain(WatchProgressDto $this$toDomain) {
        WatchProgressDto watchProgressDto;
        Intrinsics.checkNotNullParameter((Object)$this$toDomain, (String)"<this>");
        return new WatchProgress($this$toDomain.getEpisodeId(), $this$toDomain.getAnimeId(), $this$toDomain.getEpisodeNumber(), $this$toDomain.getPositionMs(), $this$toDomain.getDurationMs(), $this$toDomain.getCompleted(), watchProgressDto.getUpdatedAt());
    }
}

