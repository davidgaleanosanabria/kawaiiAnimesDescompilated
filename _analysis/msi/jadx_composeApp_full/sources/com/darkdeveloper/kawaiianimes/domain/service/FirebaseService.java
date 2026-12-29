package com.darkdeveloper.kawaiianimes.domain.service;

import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FirebaseService.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/service/FirebaseService.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\"\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\tJ\"\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\tJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J&\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00062\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0014H&J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/service/FirebaseService;", "", "initialize", "", "subscribeToTopic", "topic", "", "userId", "", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unsubscribeFromTopic", "isTopicOwnedByUser", "", "ownedAnimeTopics", "", "isTopicSyncNeeded", "markTopicsSynced", "logEvent", "name", "params", "", "setUserProperty", "key", "value", "KawaiiAnimesKMP:composeApp"})
public interface FirebaseService {
    void initialize();

    Object subscribeToTopic$7089f908$6ba04fe9(String str);

    Object unsubscribeFromTopic$7089f908$6ba04fe9(String str);

    boolean isTopicOwnedByUser$4f70807c(String str);

    boolean isTopicSyncNeeded$134632();

    void markTopicsSynced$13462e();

    void logEvent(String name, Map<String, ? extends Object> params);

    void setUserProperty(String key, String value);

    /* JADX INFO: compiled from: FirebaseService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/service/FirebaseService$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        private static Set<String> ownedAnimeTopics(FirebaseService $this, int userId) {
            return $this.ownedAnimeTopics(userId);
        }
    }

    static /* synthetic */ Object subscribeToTopic$default(FirebaseService firebaseService, String str, Integer num, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribeToTopic");
        }
        return firebaseService.subscribeToTopic$7089f908$6ba04fe9(str);
    }

    static /* synthetic */ Object unsubscribeFromTopic$default(FirebaseService firebaseService, String str, Integer num, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unsubscribeFromTopic");
        }
        return firebaseService.unsubscribeFromTopic$7089f908$6ba04fe9(str);
    }

    default Set<String> ownedAnimeTopics(int userId) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void logEvent$default(FirebaseService firebaseService, String str, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logEvent");
        }
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        firebaseService.logEvent(str, map);
    }
}
