/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.IntSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 *  kotlinx.serialization.internal.StringSerializer
 */
package com.darkdeveloper.kawaiianimes.data.remote.dto;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dto.AnimeDto$;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bO\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 \u0083\u00012\u00020\u0001:\u0004\u0082\u0001\u0083\u0001B\u00d5\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0019\u0010\u001aB\u00d1\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0004\b\u0019\u0010\u001eJ\t\u0010_\u001a\u00020\u0003H\u00c6\u0003J\t\u0010`\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010g\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010j\u001a\u00020\u0010H\u00c6\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010l\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010LJ\u0010\u0010m\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010LJ\u0010\u0010n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010LJ\u000b\u0010o\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010p\u001a\u00020\u0017H\u00c6\u0003J\t\u0010q\u001a\u00020\u0005H\u00c6\u0003J\u00e4\u0001\u0010r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010sJ\u0014\u0010t\u001a\u00020u2\b\u0010v\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010w\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010x\u001a\u00020\u0005H\u00d6\u0081\u0004J+\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020\u00002\u0006\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020\u007fH\u0001b\u0003\b\u0081\u0001\u00a2\u0006\u0003\b\u0080\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b('\u00a2\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R,\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(*\u00a2\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\"\u001a\u0004\b)\u0010$R,\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(-\u00a2\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\"\u001a\u0004\b,\u0010$R,\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(0\u00a2\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\"\u001a\u0004\b/\u0010$R,\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(3\u00a2\u0006\u000e\n\u0000\u0012\u0004\b1\u0010\"\u001a\u0004\b2\u0010$R,\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(6\u00a2\u0006\u000e\n\u0000\u0012\u0004\b4\u0010\"\u001a\u0004\b5\u0010$R*\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(9\u00a2\u0006\u000e\n\u0000\u0012\u0004\b7\u0010\"\u001a\u0004\b8\u0010$R*\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(<\u00a2\u0006\u000e\n\u0000\u0012\u0004\b:\u0010\"\u001a\u0004\b;\u0010 R,\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(?\u00a2\u0006\u000e\n\u0000\u0012\u0004\b=\u0010\"\u001a\u0004\b>\u0010$R,\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(B\u00a2\u0006\u000e\n\u0000\u0012\u0004\b@\u0010\"\u001a\u0004\bA\u0010$R*\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(F\u00a2\u0006\u000e\n\u0000\u0012\u0004\bC\u0010\"\u001a\u0004\bD\u0010ER,\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(I\u00a2\u0006\u000e\n\u0000\u0012\u0004\bG\u0010\"\u001a\u0004\bH\u0010$R.\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(N\u00a2\u0006\u0010\n\u0002\u0010M\u0012\u0004\bJ\u0010\"\u001a\u0004\bK\u0010LR.\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(Q\u00a2\u0006\u0010\n\u0002\u0010M\u0012\u0004\bO\u0010\"\u001a\u0004\bP\u0010LR.\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(T\u00a2\u0006\u0010\n\u0002\u0010M\u0012\u0004\bR\u0010\"\u001a\u0004\bS\u0010LR,\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(W\u00a2\u0006\u000e\n\u0000\u0012\u0004\bU\u0010\"\u001a\u0004\bV\u0010$R*\u0010\u0016\u001a\u00020\u00178\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b([\u00a2\u0006\u000e\n\u0000\u0012\u0004\bX\u0010\"\u001a\u0004\bY\u0010ZR*\u0010\u0018\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b%\u0012\b\b&\u0012\u0004\b\b(^\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\\\u0010\"\u001a\u0004\b]\u0010$\u00ca\u0001\u0003\b\u0085\u0001\u00ca\u0001\u000e\b\u0086\u0001\u0012\t\b\u0087\u0001\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0084\u0001"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto;", "", "id", "", "name", "", "nameAlternative", "banner", "poster", "overview", "aired", "type", "status", "genres", "rating", "voteAverage", "", "season", "broadcast", "prequel", "sequel", "related", "views", "", "updatedAt", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getName$annotations", "()V", "getName", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "n", "getNameAlternative$annotations", "getNameAlternative", "na", "getBanner$annotations", "getBanner", "b", "getPoster$annotations", "getPoster", "p", "getOverview$annotations", "getOverview", "o", "getAired$annotations", "getAired", "ai", "getType$annotations", "getType", "t", "getStatus$annotations", "getStatus", "s", "getGenres$annotations", "getGenres", "g", "getRating$annotations", "getRating", "r", "getVoteAverage$annotations", "getVoteAverage", "()D", "va", "getSeason$annotations", "getSeason", "sn", "getBroadcast$annotations", "getBroadcast", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "bc", "getPrequel$annotations", "getPrequel", "pq", "getSequel$annotations", "getSequel", "sq", "getRelated$annotations", "getRelated", "rl", "getViews$annotations", "getViews", "()J", "v", "getUpdatedAt$annotations", "getUpdatedAt", "ua", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;)Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class AnimeDto {
    public static final Companion Companion = new Companion(0);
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

    /*
     * WARNING - void declaration
     */
    private AnimeDto(int id, String name, String nameAlternative, String banner, String poster, String overview, String aired, String type, int status, String genres, String rating, double voteAverage, String season, Integer broadcast, Integer prequel, Integer sequel, String related, long views, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.id = var1_1;
        this.name = var2_2;
        this.nameAlternative = var3_3;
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

    private /* synthetic */ AnimeDto(int n, String string2, String string3, String string4, String string5, String string6, String string7, String string8, int n2, String string9, String string10, double d, String string11, Integer n3, Integer n4, Integer n5, String string12, long l, String string13, int n6) {
        if ((n6 & 4) != 0) {
            string3 = null;
        }
        if ((n6 & 8) != 0) {
            string4 = null;
        }
        if ((n6 & 0x10) != 0) {
            string5 = null;
        }
        if ((n6 & 0x20) != 0) {
            string6 = null;
        }
        if ((n6 & 0x40) != 0) {
            string7 = null;
        }
        if ((n6 & 0x200) != 0) {
            string9 = null;
        }
        if ((n6 & 0x400) != 0) {
            string10 = null;
        }
        if ((n6 & 0x800) != 0) {
            d = 0.0;
        }
        if ((n6 & 0x1000) != 0) {
            string11 = null;
        }
        if ((n6 & 0x2000) != 0) {
            n3 = null;
        }
        if ((n6 & 0x4000) != 0) {
            n4 = null;
        }
        if ((n6 & 0x8000) != 0) {
            n5 = null;
        }
        if ((n6 & 0x10000) != 0) {
            string12 = null;
        }
        if ((n6 & 0x20000) != 0) {
            l = 0L;
        }
        if ((n6 & 0x40000) != 0) {
            string13 = "";
        }
        this(n, string2, string3, string4, string5, string6, string7, string8, n2, string9, string10, d, string11, n3, n4, n5, string12, l, string13);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    private static /* synthetic */ void getName$annotations() {
    }

    public final String getNameAlternative() {
        return this.nameAlternative;
    }

    private static /* synthetic */ void getNameAlternative$annotations() {
    }

    public final String getBanner() {
        return this.banner;
    }

    private static /* synthetic */ void getBanner$annotations() {
    }

    public final String getPoster() {
        return this.poster;
    }

    private static /* synthetic */ void getPoster$annotations() {
    }

    public final String getOverview() {
        return this.overview;
    }

    private static /* synthetic */ void getOverview$annotations() {
    }

    public final String getAired() {
        return this.aired;
    }

    private static /* synthetic */ void getAired$annotations() {
    }

    public final String getType() {
        return this.type;
    }

    private static /* synthetic */ void getType$annotations() {
    }

    public final int getStatus() {
        return this.status;
    }

    private static /* synthetic */ void getStatus$annotations() {
    }

    public final String getGenres() {
        return this.genres;
    }

    private static /* synthetic */ void getGenres$annotations() {
    }

    public final String getRating() {
        return this.rating;
    }

    private static /* synthetic */ void getRating$annotations() {
    }

    public final double getVoteAverage() {
        return this.voteAverage;
    }

    private static /* synthetic */ void getVoteAverage$annotations() {
    }

    public final String getSeason() {
        return this.season;
    }

    private static /* synthetic */ void getSeason$annotations() {
    }

    public final Integer getBroadcast() {
        return this.broadcast;
    }

    private static /* synthetic */ void getBroadcast$annotations() {
    }

    public final Integer getPrequel() {
        return this.prequel;
    }

    private static /* synthetic */ void getPrequel$annotations() {
    }

    public final Integer getSequel() {
        return this.sequel;
    }

    private static /* synthetic */ void getSequel$annotations() {
    }

    public final String getRelated() {
        return this.related;
    }

    private static /* synthetic */ void getRelated$annotations() {
    }

    public final long getViews() {
        return this.views;
    }

    private static /* synthetic */ void getViews$annotations() {
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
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

    /*
     * WARNING - void declaration
     */
    private static AnimeDto copy(int id, String name, String nameAlternative, String banner, String poster, String overview, String aired, String type, int status, String genres, String rating, double voteAverage, String season, Integer broadcast, Integer prequel, Integer sequel, String related, long views, String updatedAt) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new AnimeDto(n, (String)var1_1, (String)var2_2, (String)var3_3, poster, overview, aired, type, status, genres, rating, voteAverage, season, broadcast, prequel, sequel, related, views, updatedAt);
    }

    private static /* synthetic */ AnimeDto copy$default$1d5cdcd7(AnimeDto animeDto, int n, String string2, String string3, String string4, String string5, String string6, String string7, String string8, int n2, String string9, String string10, double d, String object, Integer object2, Integer object3, Integer n3, String string11, long l, String string12, int n4) {
        if ((n4 & 1) != 0) {
            n = animeDto.id;
        }
        if ((n4 & 2) != 0) {
            string2 = animeDto.name;
        }
        if ((n4 & 4) != 0) {
            string3 = animeDto.nameAlternative;
        }
        if ((n4 & 8) != 0) {
            string4 = animeDto.banner;
        }
        if ((n4 & 0x10) != 0) {
            string5 = animeDto.poster;
        }
        if ((n4 & 0x20) != 0) {
            string6 = animeDto.overview;
        }
        if ((n4 & 0x40) != 0) {
            string7 = animeDto.aired;
        }
        if ((n4 & 0x80) != 0) {
            string8 = animeDto.type;
        }
        if ((n4 & 0x100) != 0) {
            n2 = animeDto.status;
        }
        if ((n4 & 0x200) != 0) {
            string9 = animeDto.genres;
        }
        if ((n4 & 0x400) != 0) {
            string10 = animeDto.rating;
        }
        if ((n4 & 0x800) != 0) {
            d = animeDto.voteAverage;
        }
        if ((n4 & 0x1000) != 0) {
            object = animeDto.season;
        }
        if ((n4 & 0x2000) != 0) {
            object2 = animeDto.broadcast;
        }
        if ((n4 & 0x4000) != 0) {
            object3 = animeDto.prequel;
        }
        if ((n4 & 0x8000) != 0) {
            n3 = animeDto.sequel;
        }
        if ((n4 & 0x10000) != 0) {
            string11 = animeDto.related;
        }
        if ((n4 & 0x20000) != 0) {
            l = animeDto.views;
        }
        if ((n4 & 0x40000) != 0) {
            string12 = animeDto.updatedAt;
        }
        String string13 = string2;
        String string14 = string3;
        String string15 = string4;
        String string16 = string5;
        String string17 = string6;
        String string18 = string7;
        String string19 = string9;
        String string20 = string10;
        String string21 = object;
        Integer n5 = object2;
        Integer n6 = object3;
        object3 = string12;
        long l2 = l;
        object2 = string11;
        object = n3;
        Integer n7 = n6;
        Integer n8 = n5;
        string10 = string21;
        double d2 = d;
        string9 = string20;
        String string22 = string19;
        int n9 = n2;
        string7 = string8;
        string6 = string18;
        string5 = string17;
        string4 = string16;
        string3 = string15;
        string2 = string14;
        String string23 = string13;
        int n10 = n;
        Intrinsics.checkNotNullParameter((Object)string23, (String)"name");
        Intrinsics.checkNotNullParameter((Object)string7, (String)"type");
        Intrinsics.checkNotNullParameter((Object)object3, (String)"updatedAt");
        return new AnimeDto(n10, string23, string2, string3, string4, string5, string6, string7, n9, string22, string9, d2, string10, n8, n7, (Integer)object, (String)object2, l2, (String)object3);
    }

    public final String toString() {
        return "AnimeDto(id=" + this.id + ", name=" + this.name + ", nameAlternative=" + this.nameAlternative + ", banner=" + this.banner + ", poster=" + this.poster + ", overview=" + this.overview + ", aired=" + this.aired + ", type=" + this.type + ", status=" + this.status + ", genres=" + this.genres + ", rating=" + this.rating + ", voteAverage=" + this.voteAverage + ", season=" + this.season + ", broadcast=" + this.broadcast + ", prequel=" + this.prequel + ", sequel=" + this.sequel + ", related=" + this.related + ", views=" + this.views + ", updatedAt=" + this.updatedAt + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + (this.nameAlternative == null ? 0 : this.nameAlternative.hashCode());
        n = n * 31 + (this.banner == null ? 0 : this.banner.hashCode());
        n = n * 31 + (this.poster == null ? 0 : this.poster.hashCode());
        n = n * 31 + (this.overview == null ? 0 : this.overview.hashCode());
        n = n * 31 + (this.aired == null ? 0 : this.aired.hashCode());
        n = n * 31 + this.type.hashCode();
        n = n * 31 + Integer.hashCode(this.status);
        n = n * 31 + (this.genres == null ? 0 : this.genres.hashCode());
        n = n * 31 + (this.rating == null ? 0 : this.rating.hashCode());
        n = n * 31 + Double.hashCode(this.voteAverage);
        n = n * 31 + (this.season == null ? 0 : this.season.hashCode());
        n = n * 31 + (this.broadcast == null ? 0 : ((Object)this.broadcast).hashCode());
        n = n * 31 + (this.prequel == null ? 0 : ((Object)this.prequel).hashCode());
        n = n * 31 + (this.sequel == null ? 0 : ((Object)this.sequel).hashCode());
        n = n * 31 + (this.related == null ? 0 : this.related.hashCode());
        n = n * 31 + Long.hashCode(this.views);
        n = n * 31 + this.updatedAt.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        AnimeDto animeDto;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeDto)) {
            return false;
        }
        animeDto = animeDto;
        if (this.id != animeDto.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)animeDto.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nameAlternative, (Object)animeDto.nameAlternative)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.banner, (Object)animeDto.banner)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.poster, (Object)animeDto.poster)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.overview, (Object)animeDto.overview)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.aired, (Object)animeDto.aired)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.type, (Object)animeDto.type)) {
            return false;
        }
        if (this.status != animeDto.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.genres, (Object)animeDto.genres)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.rating, (Object)animeDto.rating)) {
            return false;
        }
        if (Double.compare(this.voteAverage, animeDto.voteAverage) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.season, (Object)animeDto.season)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.broadcast, (Object)animeDto.broadcast)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.prequel, (Object)animeDto.prequel)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sequel, (Object)animeDto.sequel)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.related, (Object)animeDto.related)) {
            return false;
        }
        if (this.views != animeDto.views) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.updatedAt, (Object)animeDto.updatedAt);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(AnimeDto self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : self.nameAlternative != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.nameAlternative);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : self.banner != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.banner);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : self.poster != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.poster);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) ? true : self.overview != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.overview);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) ? true : self.aired != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.aired);
        }
        output.encodeStringElement(serialDesc, 7, self.type);
        output.encodeIntElement(serialDesc, 8, self.status);
        if (output.shouldEncodeElementDefault(serialDesc, 9) ? true : self.genres != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.genres);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) ? true : self.rating != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.rating);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) ? true : Double.compare(self.voteAverage, 0.0) != 0) {
            output.encodeDoubleElement(serialDesc, 11, self.voteAverage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) ? true : self.season != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.season);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) ? true : self.broadcast != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, (SerializationStrategy)IntSerializer.INSTANCE, (Object)self.broadcast);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) ? true : self.prequel != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, (SerializationStrategy)IntSerializer.INSTANCE, (Object)self.prequel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) ? true : self.sequel != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, (SerializationStrategy)IntSerializer.INSTANCE, (Object)self.sequel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) ? true : self.related != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, (SerializationStrategy)StringSerializer.INSTANCE, (Object)self.related);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) ? true : self.views != 0L) {
            output.encodeLongElement(serialDesc, 17, self.views);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) ? true : !Intrinsics.areEqual((Object)self.updatedAt, (Object)"")) {
            AnimeDto animeDto;
            void var2_2;
            void var1_1;
            var1_1.encodeStringElement((SerialDescriptor)var2_2, 18, animeDto.updatedAt);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ AnimeDto(int seen0, int id, String name, String nameAlternative, String banner, String poster, String overview, String aired, String type, int status, String genres, String rating, double voteAverage, String season, Integer broadcast, Integer prequel, Integer sequel, String related, long views, String updatedAt) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (387 != (0x183 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)387, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.id = var2_2;
        this.name = var3_3;
        this.nameAlternative = (seen0 & 4) == 0 ? null : nameAlternative;
        this.banner = (seen0 & 8) == 0 ? null : banner;
        this.poster = (seen0 & 0x10) == 0 ? null : poster;
        this.overview = (seen0 & 0x20) == 0 ? null : overview;
        this.aired = (seen0 & 0x40) == 0 ? null : aired;
        this.type = type;
        this.status = status;
        this.genres = (seen0 & 0x200) == 0 ? null : genres;
        this.rating = (seen0 & 0x400) == 0 ? null : rating;
        this.voteAverage = (seen0 & 0x800) == 0 ? 0.0 : voteAverage;
        this.season = (seen0 & 0x1000) == 0 ? null : season;
        this.broadcast = (seen0 & 0x2000) == 0 ? null : broadcast;
        this.prequel = (seen0 & 0x4000) == 0 ? null : prequel;
        this.sequel = (seen0 & 0x8000) == 0 ? null : sequel;
        this.related = (seen0 & 0x10000) == 0 ? null : related;
        this.views = (seen0 & 0x20000) == 0 ? 0L : views;
        if ((var1_1 & 0x40000) == 0) {
            this.updatedAt = "";
            return;
        }
        this.updatedAt = updatedAt;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dto/AnimeDto;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<AnimeDto> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

