package com.darkdeveloper.kawaiianimes.ui.navigation;

import defpackage.dl4;
import defpackage.je2;
import defpackage.of9;
import defpackage.qh8;
import defpackage.sf9;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&'B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J$\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u0015¨\u0006("}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "", "animeId", "episodeNumber", "<init>", "(II)V", "seen0", "Lsf9;", "serializationConstructorMarker", "(IIILsf9;)V", "self", "Lje2;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "Loab;", "write$Self$KawaiiAnimesKMP_composeApp", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;Lje2;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()I", "component2", "copy", "(II)Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getAnimeId", "getEpisodeNumber", "Companion", "$serializer", "com/darkdeveloper/kawaiianimes/ui/navigation/f", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@of9
public final /* data */ class LanguageSelectionKey implements AppNavKey {
    public static final int $stable = 0;
    public static final f Companion = new f();
    private final int animeId;
    private final int episodeNumber;

    public /* synthetic */ LanguageSelectionKey(int i, int i2, int i3, sf9 sf9Var) {
        if (3 != (i & 3)) {
            qh8.L(LanguageSelectionKey$$serializer.INSTANCE.getDescriptor(), i, 3);
            throw null;
        }
        this.animeId = i2;
        this.episodeNumber = i3;
    }

    public static /* synthetic */ LanguageSelectionKey copy$default(LanguageSelectionKey languageSelectionKey, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = languageSelectionKey.animeId;
        }
        if ((i3 & 2) != 0) {
            i2 = languageSelectionKey.episodeNumber;
        }
        return languageSelectionKey.copy(i, i2);
    }

    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(LanguageSelectionKey self, je2 output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.animeId);
        output.encodeIntElement(serialDesc, 1, self.episodeNumber);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAnimeId() {
        return this.animeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEpisodeNumber() {
        return this.episodeNumber;
    }

    public final LanguageSelectionKey copy(int animeId, int episodeNumber) {
        return new LanguageSelectionKey(animeId, episodeNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguageSelectionKey)) {
            return false;
        }
        LanguageSelectionKey languageSelectionKey = (LanguageSelectionKey) other;
        return this.animeId == languageSelectionKey.animeId && this.episodeNumber == languageSelectionKey.episodeNumber;
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final int getEpisodeNumber() {
        return this.episodeNumber;
    }

    public int hashCode() {
        return Integer.hashCode(this.episodeNumber) + (Integer.hashCode(this.animeId) * 31);
    }

    public String toString() {
        return dl4.m("LanguageSelectionKey(animeId=", this.animeId, ", episodeNumber=", this.episodeNumber, ")");
    }

    public LanguageSelectionKey(int i, int i2) {
        this.animeId = i;
        this.episodeNumber = i2;
    }
}
