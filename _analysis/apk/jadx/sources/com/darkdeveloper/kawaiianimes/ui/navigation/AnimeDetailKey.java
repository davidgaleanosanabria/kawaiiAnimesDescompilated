package com.darkdeveloper.kawaiianimes.ui.navigation;

import defpackage.dl4;
import defpackage.of9;
import defpackage.qh8;
import defpackage.sf9;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\tJ'\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0014¨\u0006%"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "", "animeId", "<init>", "(I)V", "seen0", "Lsf9;", "serializationConstructorMarker", "(IILsf9;)V", "self", "Lje2;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "Loab;", "write$Self$KawaiiAnimesKMP_composeApp", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;Lje2;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()I", "copy", "(I)Lcom/darkdeveloper/kawaiianimes/ui/navigation/AnimeDetailKey;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getAnimeId", "Companion", "$serializer", "com/darkdeveloper/kawaiianimes/ui/navigation/a", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@of9
public final /* data */ class AnimeDetailKey implements AppNavKey {
    public static final int $stable = 0;
    public static final a Companion = new a();
    private final int animeId;

    public /* synthetic */ AnimeDetailKey(int i, int i2, sf9 sf9Var) {
        if (1 == (i & 1)) {
            this.animeId = i2;
        } else {
            qh8.L(AnimeDetailKey$$serializer.INSTANCE.getDescriptor(), i, 1);
            throw null;
        }
    }

    public static /* synthetic */ AnimeDetailKey copy$default(AnimeDetailKey animeDetailKey, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = animeDetailKey.animeId;
        }
        return animeDetailKey.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAnimeId() {
        return this.animeId;
    }

    public final AnimeDetailKey copy(int animeId) {
        return new AnimeDetailKey(animeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AnimeDetailKey) && this.animeId == ((AnimeDetailKey) other).animeId;
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public int hashCode() {
        return Integer.hashCode(this.animeId);
    }

    public String toString() {
        return dl4.h(this.animeId, "AnimeDetailKey(animeId=", ")");
    }

    public AnimeDetailKey(int i) {
        this.animeId = i;
    }
}
