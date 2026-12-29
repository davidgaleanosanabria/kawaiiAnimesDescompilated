package com.darkdeveloper.kawaiianimes.domain.service;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: NetworkMonitor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH&J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;", "", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "startMonitoring", "", "stopMonitoring", "refresh", "isOfflineBeforePlayback", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nNetworkMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkMonitor.kt\ncom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public interface NetworkMonitor {
    StateFlow<NetworkState> getState();

    void refresh();

    /* JADX INFO: compiled from: NetworkMonitor.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor$DefaultImpls.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
    public static final class DefaultImpls {
        @Deprecated
        private static void startMonitoring(NetworkMonitor $this) {
            $this.startMonitoring();
        }

        @Deprecated
        private static void stopMonitoring(NetworkMonitor $this) {
            $this.stopMonitoring();
        }

        @Deprecated
        private static boolean isOfflineBeforePlayback(NetworkMonitor $this) {
            return $this.isOfflineBeforePlayback();
        }
    }

    default void startMonitoring() {
    }

    default void stopMonitoring() {
    }

    default boolean isOfflineBeforePlayback() {
        refresh();
        NetworkState it = (NetworkState) getState().getValue();
        return it.isDetermined() && !it.isAvailable();
    }
}
