package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: AnimeDto.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto.class */
@StabilityInferred(parameters = 1)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bO\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u0083\u00012\u00020\u0001:\u0004\u0082\u0001\u0083\u0001BÕ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aBÑ\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0019\u0010\u001eJ\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010f\u001a\u00020\u0005HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010j\u001a\u00020\u0010HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010LJ\u0010\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010LJ\u0010\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010LJ\u000b\u0010o\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010p\u001a\u00020\u0017HÆ\u0003J\t\u0010q\u001a\u00020\u0005HÆ\u0003Jä\u0001\u0010r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010sJ\u0014\u0010t\u001a\u00020u2\b\u0010v\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010w\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010x\u001a\u00020\u0005HÖ\u0081\u0004J+\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020\u00002\u0006\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020\u007fH\u0001b\u0003\b\u0081\u0001¢\u0006\u0003\b\u0080\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b('¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R,\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(*¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\"\u001a\u0004\b)\u0010$R,\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(-¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\"\u001a\u0004\b,\u0010$R,\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(0¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\"\u001a\u0004\b/\u0010$R,\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(3¢\u0006\u000e\n\u0000\u0012\u0004\b1\u0010\"\u001a\u0004\b2\u0010$R,\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(6¢\u0006\u000e\n\u0000\u0012\u0004\b4\u0010\"\u001a\u0004\b5\u0010$R*\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(9¢\u0006\u000e\n\u0000\u0012\u0004\b7\u0010\"\u001a\u0004\b8\u0010$R*\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(<¢\u0006\u000e\n\u0000\u0012\u0004\b:\u0010\"\u001a\u0004\b;\u0010 R,\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(?¢\u0006\u000e\n\u0000\u0012\u0004\b=\u0010\"\u001a\u0004\b>\u0010$R,\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(B¢\u0006\u000e\n\u0000\u0012\u0004\b@\u0010\"\u001a\u0004\bA\u0010$R*\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(F¢\u0006\u000e\n\u0000\u0012\u0004\bC\u0010\"\u001a\u0004\bD\u0010ER,\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(I¢\u0006\u000e\n\u0000\u0012\u0004\bG\u0010\"\u001a\u0004\bH\u0010$R.\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(N¢\u0006\u0010\n\u0002\u0010M\u0012\u0004\bJ\u0010\"\u001a\u0004\bK\u0010LR.\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(Q¢\u0006\u0010\n\u0002\u0010M\u0012\u0004\bO\u0010\"\u001a\u0004\bP\u0010LR.\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(T¢\u0006\u0010\n\u0002\u0010M\u0012\u0004\bR\u0010\"\u001a\u0004\bS\u0010LR,\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(W¢\u0006\u000e\n\u0000\u0012\u0004\bU\u0010\"\u001a\u0004\bV\u0010$R*\u0010\u0016\u001a\u00020\u00178\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b([¢\u0006\u000e\n\u0000\u0012\u0004\bX\u0010\"\u001a\u0004\bY\u0010ZR*\u0010\u0018\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(^¢\u0006\u000e\n\u0000\u0012\u0004\b\\\u0010\"\u001a\u0004\b]\u0010$Ê\u0001\u0003\b\u0085\u0001Ê\u0001\u000e\b\u0086\u0001\u0012\t\b\u0087\u0001\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0084\u0001"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto;", "", "id", "", "name", "", "nameAlternative", "banner", "poster", "overview", "aired", "type", "status", "genres", "rating", "voteAverage", "", "season", "broadcast", "prequel", "sequel", "related", "views", "", "updatedAt", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getName$annotations", "()V", "getName", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "n", "getNameAlternative$annotations", "getNameAlternative", "na", "getBanner$annotations", "getBanner", "b", "getPoster$annotations", "getPoster", "p", "getOverview$annotations", "getOverview", "o", "getAired$annotations", "getAired", "ai", "getType$annotations", "getType", "t", "getStatus$annotations", "getStatus", "s", "getGenres$annotations", "getGenres", "g", "getRating$annotations", "getRating", "r", "getVoteAverage$annotations", "getVoteAverage", "()D", "va", "getSeason$annotations", "getSeason", "sn", "getBroadcast$annotations", "getBroadcast", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "bc", "getPrequel$annotations", "getPrequel", "pq", "getSequel$annotations", "getSequel", "sq", "getRelated$annotations", "getRelated", "rl", "getViews$annotations", "getViews", "()J", "v", "getUpdatedAt$annotations", "getUpdatedAt", "ua", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;)Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AnimeDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int id;
    private final String name;
    private final String nameAlternative;
    private final String banner;
    private final String poster;
    private final String overview;
    private final String aired;
    private final String type;
    private final int status;
    private final String genres;
    private final String rating;
    private final double voteAverage;
    private final String season;
    private final Integer broadcast;
    private final Integer prequel;
    private final Integer sequel;
    private final String related;
    private final long views;
    private final String updatedAt;

    @JvmField
    private static int $stable;

    private static /* synthetic */ void getName$annotations() {
    }

    private static /* synthetic */ void getNameAlternative$annotations() {
    }

    private static /* synthetic */ void getBanner$annotations() {
    }

    private static /* synthetic */ void getPoster$annotations() {
    }

    private static /* synthetic */ void getOverview$annotations() {
    }

    private static /* synthetic */ void getAired$annotations() {
    }

    private static /* synthetic */ void getType$annotations() {
    }

    private static /* synthetic */ void getStatus$annotations() {
    }

    private static /* synthetic */ void getGenres$annotations() {
    }

    private static /* synthetic */ void getRating$annotations() {
    }

    private static /* synthetic */ void getVoteAverage$annotations() {
    }

    private static /* synthetic */ void getSeason$annotations() {
    }

    private static /* synthetic */ void getBroadcast$annotations() {
    }

    private static /* synthetic */ void getPrequel$annotations() {
    }

    private static /* synthetic */ void getSequel$annotations() {
    }

    private static /* synthetic */ void getRelated$annotations() {
    }

    private static /* synthetic */ void getViews$annotations() {
    }

    private static /* synthetic */ void getUpdatedAt$annotations() {
    }

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.nameAlternative;
    }

    private String component4() {
        return this.banner;
    }

    private String component5() {
        return this.poster;
    }

    private String component6() {
        return this.overview;
    }

    private String component7() {
        return this.aired;
    }

    private String component8() {
        return this.type;
    }

    private int component9() {
        return this.status;
    }

    private String component10() {
        return this.genres;
    }

    private String component11() {
        return this.rating;
    }

    private double component12() {
        return this.voteAverage;
    }

    private String component13() {
        return this.season;
    }

    private Integer component14() {
        return this.broadcast;
    }

    private Integer component15() {
        return this.prequel;
    }

    private Integer component16() {
        return this.sequel;
    }

    private String component17() {
        return this.related;
    }

    private long component18() {
        return this.views;
    }

    private String component19() {
        return this.updatedAt;
    }

    private static AnimeDto copy(int id, String name, String nameAlternative, String banner, String poster, String overview, String aired, String type, int status, String genres, String rating, double voteAverage, String season, Integer broadcast, Integer prequel, Integer sequel, String related, long views, String updatedAt) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new AnimeDto(id, name, nameAlternative, banner, poster, overview, aired, type, status, genres, rating, voteAverage, season, broadcast, prequel, sequel, related, views, updatedAt);
    }

    public final String toString() {
        int i = this.id;
        String str = this.name;
        String str2 = this.nameAlternative;
        String str3 = this.banner;
        String str4 = this.poster;
        String str5 = this.overview;
        String str6 = this.aired;
        String str7 = this.type;
        int i2 = this.status;
        String str8 = this.genres;
        String str9 = this.rating;
        double d = this.voteAverage;
        String str10 = this.season;
        Integer num = this.broadcast;
        Integer num2 = this.prequel;
        Integer num3 = this.sequel;
        String str11 = this.related;
        long j = this.views;
        String str12 = this.updatedAt;
        return "AnimeDto(id=" + i + ", name=" + str + ", nameAlternative=" + str2 + ", banner=" + str3 + ", poster=" + str4 + ", overview=" + str5 + ", aired=" + str6 + ", type=" + str7 + ", status=" + i2 + ", genres=" + str8 + ", rating=" + str9 + ", voteAverage=" + d + ", season=" + i + ", broadcast=" + str10 + ", prequel=" + num + ", sequel=" + num2 + ", related=" + num3 + ", views=" + str11 + ", updatedAt=" + j + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + (this.nameAlternative == null ? 0 : this.nameAlternative.hashCode())) * 31) + (this.banner == null ? 0 : this.banner.hashCode())) * 31) + (this.poster == null ? 0 : this.poster.hashCode())) * 31) + (this.overview == null ? 0 : this.overview.hashCode())) * 31) + (this.aired == null ? 0 : this.aired.hashCode())) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + (this.genres == null ? 0 : this.genres.hashCode())) * 31) + (this.rating == null ? 0 : this.rating.hashCode())) * 31) + Double.hashCode(this.voteAverage)) * 31) + (this.season == null ? 0 : this.season.hashCode())) * 31) + (this.broadcast == null ? 0 : this.broadcast.hashCode())) * 31) + (this.prequel == null ? 0 : this.prequel.hashCode())) * 31) + (this.sequel == null ? 0 : this.sequel.hashCode())) * 31) + (this.related == null ? 0 : this.related.hashCode())) * 31) + Long.hashCode(this.views)) * 31) + this.updatedAt.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeDto)) {
            return false;
        }
        AnimeDto animeDto = (AnimeDto) other;
        return this.id == animeDto.id && Intrinsics.areEqual(this.name, animeDto.name) && Intrinsics.areEqual(this.nameAlternative, animeDto.nameAlternative) && Intrinsics.areEqual(this.banner, animeDto.banner) && Intrinsics.areEqual(this.poster, animeDto.poster) && Intrinsics.areEqual(this.overview, animeDto.overview) && Intrinsics.areEqual(this.aired, animeDto.aired) && Intrinsics.areEqual(this.type, animeDto.type) && this.status == animeDto.status && Intrinsics.areEqual(this.genres, animeDto.genres) && Intrinsics.areEqual(this.rating, animeDto.rating) && Double.compare(this.voteAverage, animeDto.voteAverage) == 0 && Intrinsics.areEqual(this.season, animeDto.season) && Intrinsics.areEqual(this.broadcast, animeDto.broadcast) && Intrinsics.areEqual(this.prequel, animeDto.prequel) && Intrinsics.areEqual(this.sequel, animeDto.sequel) && Intrinsics.areEqual(this.related, animeDto.related) && this.views == animeDto.views && Intrinsics.areEqual(this.updatedAt, animeDto.updatedAt);
    }

    /* JADX INFO: compiled from: AnimeDto.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<AnimeDto> serializer() {
            return AnimeDto$$serializer.INSTANCE;
        }
    }

    private AnimeDto(int id, String name, String nameAlternative, String banner, String poster, String overview, String aired, String type, int status, String genres, String rating, double voteAverage, String season, Integer broadcast, Integer prequel, Integer sequel, String related, long views, String updatedAt) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = id;
        this.name = name;
        this.nameAlternative = nameAlternative;
        this.banner = banner;
        this.poster = poster;
        this.overview = overview;
        this.aired = aired;
        this.type = type;
        this.status = status;
        this.genres = genres;
        this.rating = rating;
        this.voteAverage = voteAverage;
        this.season = season;
        this.broadcast = broadcast;
        this.prequel = prequel;
        this.sequel = sequel;
        this.related = related;
        this.views = views;
        this.updatedAt = updatedAt;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(AnimeDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 2) || self.nameAlternative != null;
        if (z) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.nameAlternative);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 3) || self.banner != null;
        if (z2) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.banner);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 4) || self.poster != null;
        if (z3) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.poster);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 5) || self.overview != null;
        if (z4) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.overview);
        }
        boolean z5 = output.shouldEncodeElementDefault(serialDesc, 6) || self.aired != null;
        if (z5) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.aired);
        }
        output.encodeStringElement(serialDesc, 7, self.type);
        output.encodeIntElement(serialDesc, 8, self.status);
        boolean z6 = output.shouldEncodeElementDefault(serialDesc, 9) || self.genres != null;
        if (z6) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.genres);
        }
        boolean z7 = output.shouldEncodeElementDefault(serialDesc, 10) || self.rating != null;
        if (z7) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.rating);
        }
        boolean z8 = output.shouldEncodeElementDefault(serialDesc, 11) || Double.compare(self.voteAverage, 0.0d) != 0;
        if (z8) {
            output.encodeDoubleElement(serialDesc, 11, self.voteAverage);
        }
        boolean z9 = output.shouldEncodeElementDefault(serialDesc, 12) || self.season != null;
        if (z9) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.season);
        }
        boolean z10 = output.shouldEncodeElementDefault(serialDesc, 13) || self.broadcast != null;
        if (z10) {
            output.encodeNullableSerializableElement(serialDesc, 13, IntSerializer.INSTANCE, self.broadcast);
        }
        boolean z11 = output.shouldEncodeElementDefault(serialDesc, 14) || self.prequel != null;
        if (z11) {
            output.encodeNullableSerializableElement(serialDesc, 14, IntSerializer.INSTANCE, self.prequel);
        }
        boolean z12 = output.shouldEncodeElementDefault(serialDesc, 15) || self.sequel != null;
        if (z12) {
            output.encodeNullableSerializableElement(serialDesc, 15, IntSerializer.INSTANCE, self.sequel);
        }
        boolean z13 = output.shouldEncodeElementDefault(serialDesc, 16) || self.related != null;
        if (z13) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.related);
        }
        boolean z14 = output.shouldEncodeElementDefault(serialDesc, 17) || self.views != 0;
        if (z14) {
            output.encodeLongElement(serialDesc, 17, self.views);
        }
        boolean z15 = output.shouldEncodeElementDefault(serialDesc, 18) || !Intrinsics.areEqual(self.updatedAt, "");
        if (z15) {
            output.encodeStringElement(serialDesc, 18, self.updatedAt);
        }
    }

    public /* synthetic */ AnimeDto(int seen0, int id, String name, String nameAlternative, String banner, String poster, String overview, String aired, String type, int status, String genres, String rating, double voteAverage, String season, Integer broadcast, Integer prequel, Integer sequel, String related, long views, String updatedAt) {
        if (387 != (387 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 387, AnimeDto$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.name = name;
        if ((seen0 & 4) == 0) {
            this.nameAlternative = null;
        } else {
            this.nameAlternative = nameAlternative;
        }
        if ((seen0 & 8) == 0) {
            this.banner = null;
        } else {
            this.banner = banner;
        }
        if ((seen0 & 16) == 0) {
            this.poster = null;
        } else {
            this.poster = poster;
        }
        if ((seen0 & 32) == 0) {
            this.overview = null;
        } else {
            this.overview = overview;
        }
        if ((seen0 & 64) == 0) {
            this.aired = null;
        } else {
            this.aired = aired;
        }
        this.type = type;
        this.status = status;
        if ((seen0 & 512) == 0) {
            this.genres = null;
        } else {
            this.genres = genres;
        }
        if ((seen0 & 1024) == 0) {
            this.rating = null;
        } else {
            this.rating = rating;
        }
        if ((seen0 & 2048) == 0) {
            this.voteAverage = 0.0d;
        } else {
            this.voteAverage = voteAverage;
        }
        if ((seen0 & 4096) == 0) {
            this.season = null;
        } else {
            this.season = season;
        }
        if ((seen0 & 8192) == 0) {
            this.broadcast = null;
        } else {
            this.broadcast = broadcast;
        }
        if ((seen0 & 16384) == 0) {
            this.prequel = null;
        } else {
            this.prequel = prequel;
        }
        if ((seen0 & 32768) == 0) {
            this.sequel = null;
        } else {
            this.sequel = sequel;
        }
        if ((seen0 & 65536) == 0) {
            this.related = null;
        } else {
            this.related = related;
        }
        if ((seen0 & 131072) == 0) {
            this.views = 0L;
        } else {
            this.views = views;
        }
        if ((seen0 & User32.WS_THICKFRAME) == 0) {
            this.updatedAt = "";
        } else {
            this.updatedAt = updatedAt;
        }
    }

    private /* synthetic */ AnimeDto(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, String str8, String str9, double d, String str10, Integer num, Integer num2, Integer num3, String str11, long j, String str12, int i3) {
        this(i, str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? null : str5, (i3 & 64) != 0 ? null : str6, str7, i2, (i3 & 512) != 0 ? null : str8, (i3 & 1024) != 0 ? null : str9, (i3 & 2048) != 0 ? 0.0d : d, (i3 & 4096) != 0 ? null : str10, (i3 & 8192) != 0 ? null : num, (i3 & 16384) != 0 ? null : num2, (i3 & 32768) != 0 ? null : num3, (i3 & 65536) != 0 ? null : str11, (i3 & 131072) != 0 ? 0L : j, (i3 & User32.WS_THICKFRAME) != 0 ? "" : str12);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameAlternative() {
        return this.nameAlternative;
    }

    public final String getBanner() {
        return this.banner;
    }

    public final String getPoster() {
        return this.poster;
    }

    public final String getOverview() {
        return this.overview;
    }

    public final String getAired() {
        return this.aired;
    }

    public final String getType() {
        return this.type;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getGenres() {
        return this.genres;
    }

    public final String getRating() {
        return this.rating;
    }

    public final double getVoteAverage() {
        return this.voteAverage;
    }

    public final String getSeason() {
        return this.season;
    }

    public final Integer getBroadcast() {
        return this.broadcast;
    }

    public final Integer getPrequel() {
        return this.prequel;
    }

    public final Integer getSequel() {
        return this.sequel;
    }

    public final String getRelated() {
        return this.related;
    }

    public final long getViews() {
        return this.views;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    private static /* synthetic */ AnimeDto copy$default$1d5cdcd7(AnimeDto animeDto, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, String str8, String str9, double d, String str10, Integer num, Integer num2, Integer num3, String str11, long j, String str12, int i3) {
        if ((i3 & 1) != 0) {
            i = animeDto.id;
        }
        if ((i3 & 2) != 0) {
            str = animeDto.name;
        }
        if ((i3 & 4) != 0) {
            str2 = animeDto.nameAlternative;
        }
        if ((i3 & 8) != 0) {
            str3 = animeDto.banner;
        }
        if ((i3 & 16) != 0) {
            str4 = animeDto.poster;
        }
        if ((i3 & 32) != 0) {
            str5 = animeDto.overview;
        }
        if ((i3 & 64) != 0) {
            str6 = animeDto.aired;
        }
        if ((i3 & 128) != 0) {
            str7 = animeDto.type;
        }
        if ((i3 & 256) != 0) {
            i2 = animeDto.status;
        }
        if ((i3 & 512) != 0) {
            str8 = animeDto.genres;
        }
        if ((i3 & 1024) != 0) {
            str9 = animeDto.rating;
        }
        if ((i3 & 2048) != 0) {
            d = animeDto.voteAverage;
        }
        if ((i3 & 4096) != 0) {
            str10 = animeDto.season;
        }
        if ((i3 & 8192) != 0) {
            num = animeDto.broadcast;
        }
        if ((i3 & 16384) != 0) {
            num2 = animeDto.prequel;
        }
        if ((i3 & 32768) != 0) {
            num3 = animeDto.sequel;
        }
        if ((i3 & 65536) != 0) {
            str11 = animeDto.related;
        }
        if ((i3 & 131072) != 0) {
            j = animeDto.views;
        }
        if ((i3 & User32.WS_THICKFRAME) != 0) {
            str12 = animeDto.updatedAt;
        }
        String str13 = str;
        String str14 = str7;
        String str15 = str12;
        Intrinsics.checkNotNullParameter(str13, "name");
        Intrinsics.checkNotNullParameter(str14, "type");
        Intrinsics.checkNotNullParameter(str15, "updatedAt");
        return new AnimeDto(i, str13, str2, str3, str4, str5, str6, str14, i2, str8, str9, d, str10, num, num2, num3, str11, j, str15);
    }
}
