package com.darkdeveloper.kawaiianimes.data.cache;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: AppCacheManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/AppCacheManager.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH¦@¢\u0006\u0002\u0010\bJ\u000e\u0010\u000f\u001a\u00020\nH¦@¢\u0006\u0002\u0010\bR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;", "", "supportsEpisodeCache", "", "getSupportsEpisodeCache", "()Z", "usage", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setTotalLimit", "", "sizeMb", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearEpisodes", "clearApp", "KawaiiAnimesKMP:composeApp"})
public interface AppCacheManager {
    Object usage(Continuation<? super CacheUsage> continuation);

    Object setTotalLimit(int i, Continuation<? super Unit> continuation);

    Object clearEpisodes(Continuation<? super Unit> continuation);

    Object clearApp(Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: AppCacheManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cache/AppCacheManager$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        private static boolean getSupportsEpisodeCache(AppCacheManager $this) {
            return $this.getSupportsEpisodeCache();
        }
    }

    default boolean getSupportsEpisodeCache() {
        return true;
    }
}
