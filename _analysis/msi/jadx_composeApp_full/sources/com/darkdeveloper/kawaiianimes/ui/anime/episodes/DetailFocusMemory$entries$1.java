package com.darkdeveloper.kawaiianimes.ui.anime.episodes;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailFocusMemory.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory$entries$1.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010'\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\bH\u0014¨\u0006\t"}, d2 = {"com/darkdeveloper/kawaiianimes/ui/anime/episodes/DetailFocusMemory$entries$1", "Ljava/util/LinkedHashMap;", "", "Lcom/darkdeveloper/kawaiianimes/ui/anime/episodes/SavedDetail;", "Lkotlin/collections/LinkedHashMap;", "removeEldestEntry", "", "eldest", "", "KawaiiAnimesKMP:composeApp"})
public final class DetailFocusMemory$entries$1 extends LinkedHashMap<Integer, SavedDetail> {
    private /* synthetic */ DetailFocusMemory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DetailFocusMemory$entries$1(DetailFocusMemory $receiver) {
        super(16, 0.75f, true);
        this.this$0 = $receiver;
    }

    private /* bridge */ boolean containsValue(SavedDetail p0) {
        return super.containsValue((Object) p0);
    }

    private /* bridge */ SavedDetail get(Integer p0) {
        return (SavedDetail) super.get((Object) p0);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object key) {
        if (key instanceof Integer) {
            return get((Integer) key);
        }
        return null;
    }

    /* JADX INFO: renamed from: get, reason: collision with other method in class */
    private /* bridge */ SavedDetail m787get(Object key) {
        if (key instanceof Integer) {
            return get((Integer) key);
        }
        return null;
    }

    private /* bridge */ SavedDetail getOrDefault(Integer p0, SavedDetail p1) {
        return (SavedDetail) super.getOrDefault((Object) p0, p1);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object key, Object defaultValue) {
        return !(key instanceof Integer) ? defaultValue : getOrDefault((Integer) key, (SavedDetail) defaultValue);
    }

    private /* bridge */ SavedDetail getOrDefault(Object key, SavedDetail defaultValue) {
        return !(key instanceof Integer) ? defaultValue : getOrDefault((Integer) key, defaultValue);
    }

    private /* bridge */ Collection<SavedDetail> getValues() {
        return super.values();
    }

    private /* bridge */ int getSize() {
        return super.size();
    }

    private /* bridge */ boolean containsKey(Integer p0) {
        return super.containsKey((Object) p0);
    }

    private /* bridge */ SavedDetail remove(Integer p0) {
        return (SavedDetail) super.remove((Object) p0);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object key) {
        if (key instanceof Integer) {
            return remove((Integer) key);
        }
        return null;
    }

    /* JADX INFO: renamed from: remove, reason: collision with other method in class */
    private /* bridge */ SavedDetail m788remove(Object key) {
        if (key instanceof Integer) {
            return remove((Integer) key);
        }
        return null;
    }

    private /* bridge */ boolean remove(Integer p0, SavedDetail p1) {
        return super.remove((Object) p0, (Object) p1);
    }

    private /* bridge */ Set<Integer> getKeys() {
        return super.keySet();
    }

    private /* bridge */ Set<Map.Entry<Integer, SavedDetail>> getEntries() {
        return super.entrySet();
    }

    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry<Integer, SavedDetail> eldest) {
        Intrinsics.checkNotNullParameter(eldest, "eldest");
        return size() > this.this$0.capacity;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object value) {
        if (value instanceof SavedDetail) {
            return super.containsValue(value);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<SavedDetail> values() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return super.size();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object key) {
        if (key instanceof Integer) {
            return super.containsKey(key);
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object key, Object value) {
        if ((key instanceof Integer) && (value instanceof SavedDetail)) {
            return super.remove(key, value);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Integer> keySet() {
        return super.keySet();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<Integer, SavedDetail>> entrySet() {
        return super.entrySet();
    }
}
