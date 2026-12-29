package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DetailFocusMemory.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000/\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000*\u0001\u0007\b\u0001\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0003J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012Ê\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory;", "", "capacity", "", "<init>", "(I)V", "entries", "com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory$entries$1", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory$entries$1;", "get", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/SavedDetail;", "animeId", "put", "", "saved", "clear", "size", "getSize", "()I", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDetailFocusMemory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailFocusMemory.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class DetailFocusMemory {
    private static Companion Companion;
    private final int capacity;
    private final DetailFocusMemory$entries$1 entries;

    @JvmField
    private static int $stable;
    private static int DEFAULT_CAPACITY = 16;
    private static final int INITIAL_SIZE = 16;
    private static final float LOAD_FACTOR = 0.75f;

    public DetailFocusMemory() {
        this(0, 1);
    }

    static {
        new Companion((byte) 0);
    }

    private DetailFocusMemory(int capacity) {
        this.capacity = capacity;
        this.entries = new DetailFocusMemory$entries$1(this);
    }

    public /* synthetic */ DetailFocusMemory(int i, int i2) {
        this(INITIAL_SIZE);
    }

    public final synchronized SavedDetail get(int animeId) {
        return (SavedDetail) this.entries.get((Object) Integer.valueOf(animeId));
    }

    public final synchronized void put(int animeId, SavedDetail saved) {
        Intrinsics.checkNotNullParameter(saved, "saved");
        this.entries.put(Integer.valueOf(animeId), saved);
    }

    private synchronized void clear() {
        this.entries.clear();
    }

    private int getSize() {
        int size;
        synchronized (this) {
            size = this.entries.size();
        }
        return size;
    }

    /* JADX INFO: compiled from: DetailFocusMemory.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory$Companion;", "", "<init>", "()V", "DEFAULT_CAPACITY", "", "INITIAL_SIZE", "LOAD_FACTOR", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }
}
