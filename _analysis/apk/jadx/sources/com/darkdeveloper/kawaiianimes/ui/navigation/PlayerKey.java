package com.darkdeveloper.kawaiianimes.ui.navigation;

import defpackage.dl4;
import defpackage.e5a;
import defpackage.fu2;
import defpackage.je2;
import defpackage.ll7;
import defpackage.of9;
import defpackage.qh8;
import defpackage.rz1;
import defpackage.sf9;
import defpackage.vc5;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-.B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ:\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001bJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0018J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b+\u0010\u001b¨\u0006/"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "", "animeId", "episodeNumber", "", "languageCode", "offlineLocalPath", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "seen0", "Lsf9;", "serializationConstructorMarker", "(IIILjava/lang/String;Ljava/lang/String;Lsf9;)V", "self", "Lje2;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "Loab;", "write$Self$KawaiiAnimesKMP_composeApp", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;Lje2;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "copy", "(IILjava/lang/String;Ljava/lang/String;)Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getAnimeId", "getEpisodeNumber", "Ljava/lang/String;", "getLanguageCode", "getOfflineLocalPath", "Companion", "$serializer", "com/darkdeveloper/kawaiianimes/ui/navigation/g", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@of9
public final /* data */ class PlayerKey implements AppNavKey {
    public static final int $stable = 0;
    public static final g Companion = new g();
    private final int animeId;
    private final int episodeNumber;
    private final String languageCode;
    private final String offlineLocalPath;

    public /* synthetic */ PlayerKey(int i, int i2, int i3, String str, String str2, sf9 sf9Var) {
        if (7 != (i & 7)) {
            qh8.L(PlayerKey$$serializer.INSTANCE.getDescriptor(), i, 7);
            throw null;
        }
        this.animeId = i2;
        this.episodeNumber = i3;
        this.languageCode = str;
        if ((i & 8) == 0) {
            this.offlineLocalPath = null;
        } else {
            this.offlineLocalPath = str2;
        }
    }

    public static /* synthetic */ PlayerKey copy$default(PlayerKey playerKey, int i, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = playerKey.animeId;
        }
        if ((i3 & 2) != 0) {
            i2 = playerKey.episodeNumber;
        }
        if ((i3 & 4) != 0) {
            str = playerKey.languageCode;
        }
        if ((i3 & 8) != 0) {
            str2 = playerKey.offlineLocalPath;
        }
        return playerKey.copy(i, i2, str, str2);
    }

    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(PlayerKey self, je2 output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.animeId);
        output.encodeIntElement(serialDesc, 1, self.episodeNumber);
        output.encodeStringElement(serialDesc, 2, self.languageCode);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.offlineLocalPath != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, e5a.a, self.offlineLocalPath);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAnimeId() {
        return this.animeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEpisodeNumber() {
        return this.episodeNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLanguageCode() {
        return this.languageCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfflineLocalPath() {
        return this.offlineLocalPath;
    }

    public final PlayerKey copy(int animeId, int episodeNumber, String languageCode, String offlineLocalPath) {
        languageCode.getClass();
        return new PlayerKey(animeId, episodeNumber, languageCode, offlineLocalPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerKey)) {
            return false;
        }
        PlayerKey playerKey = (PlayerKey) other;
        return this.animeId == playerKey.animeId && this.episodeNumber == playerKey.episodeNumber && vc5.c(this.languageCode, playerKey.languageCode) && vc5.c(this.offlineLocalPath, playerKey.offlineLocalPath);
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final int getEpisodeNumber() {
        return this.episodeNumber;
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public final String getOfflineLocalPath() {
        return this.offlineLocalPath;
    }

    public int hashCode() {
        int iE = ll7.e(rz1.d(this.episodeNumber, Integer.hashCode(this.animeId) * 31, 31), 31, this.languageCode);
        String str = this.offlineLocalPath;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        int i = this.animeId;
        int i2 = this.episodeNumber;
        return rz1.p(dl4.s("PlayerKey(animeId=", i, ", episodeNumber=", i2, ", languageCode="), this.languageCode, ", offlineLocalPath=", this.offlineLocalPath, ")");
    }

    public PlayerKey(int i, int i2, String str, String str2) {
        str.getClass();
        this.animeId = i;
        this.episodeNumber = i2;
        this.languageCode = str;
        this.offlineLocalPath = str2;
    }

    public /* synthetic */ PlayerKey(int i, int i2, String str, String str2, int i3, fu2 fu2Var) {
        this(i, i2, str, (i3 & 8) != 0 ? null : str2);
    }
}
