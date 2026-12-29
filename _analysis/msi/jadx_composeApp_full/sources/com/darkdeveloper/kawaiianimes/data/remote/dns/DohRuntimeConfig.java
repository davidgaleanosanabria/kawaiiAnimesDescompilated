package com.darkdeveloper.kawaiianimes.data.remote.dns;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DohRuntimeConfig.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DohRuntimeConfig.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nÊ\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohRuntimeConfig;", "", "<init>", "()V", "mutableSettings", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohRuntimeSettings;", "settings", "Lkotlinx/coroutines/flow/StateFlow;", "getSettings", "()Lkotlinx/coroutines/flow/StateFlow;", "update", "", "enabled", "", "provider", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DohRuntimeConfig {
    public static final DohRuntimeConfig INSTANCE = new DohRuntimeConfig();
    private static final MutableStateFlow<DohRuntimeSettings> mutableSettings;
    private static final StateFlow<DohRuntimeSettings> settings;

    @JvmField
    private static int $stable;

    private DohRuntimeConfig() {
    }

    static {
        MutableStateFlow<DohRuntimeSettings> MutableStateFlow = StateFlowKt.MutableStateFlow(new DohRuntimeSettings(false, null, 3));
        mutableSettings = MutableStateFlow;
        settings = FlowKt.asStateFlow(MutableStateFlow);
    }

    public static StateFlow<DohRuntimeSettings> getSettings() {
        return settings;
    }

    public static void update(boolean enabled, String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        mutableSettings.setValue(new DohRuntimeSettings(enabled, provider));
    }
}
