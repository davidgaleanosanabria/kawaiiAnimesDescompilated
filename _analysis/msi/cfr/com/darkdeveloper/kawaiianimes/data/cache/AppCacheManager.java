/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 */
package com.darkdeveloper.kawaiianimes.data.cache;

import com.darkdeveloper.kawaiianimes.data.cache.CacheUsage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u000f\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\bR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0010\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cache/AppCacheManager;", "", "supportsEpisodeCache", "", "getSupportsEpisodeCache", "()Z", "usage", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setTotalLimit", "", "sizeMb", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearEpisodes", "clearApp", "KawaiiAnimesKMP:composeApp"})
public interface AppCacheManager {
    default public boolean getSupportsEpisodeCache() {
        return true;
    }

    public Object usage(Continuation<? super CacheUsage> var1);

    public Object setTotalLimit(int var1, Continuation<? super Unit> var2);

    public Object clearEpisodes(Continuation<? super Unit> var1);

    public Object clearApp(Continuation<? super Unit> var1);

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        @Deprecated
        private static boolean getSupportsEpisodeCache(AppCacheManager $this) {
            return $this.getSupportsEpisodeCache();
        }
    }
}

