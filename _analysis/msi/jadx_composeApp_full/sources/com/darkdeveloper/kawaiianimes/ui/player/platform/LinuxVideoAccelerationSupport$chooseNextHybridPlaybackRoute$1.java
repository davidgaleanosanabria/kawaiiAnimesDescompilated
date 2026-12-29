package com.darkdeveloper.kawaiianimes.ui.player.platform;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinuxVideoAccelerationSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$chooseNextHybridPlaybackRoute$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class LinuxVideoAccelerationSupport$chooseNextHybridPlaybackRoute$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    LinuxVideoAccelerationSupport$chooseNextHybridPlaybackRoute$1(Object receiver0) {
        super(1, receiver0, Set.class, "contains", "contains(Ljava/lang/Object;)Z", 0);
    }

    private Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((Set) ((CallableReference) this).receiver).contains(p0));
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        String str = (String) p1;
        Intrinsics.checkNotNullParameter(str, "p0");
        return Boolean.valueOf(((Set) ((CallableReference) this).receiver).contains(str));
    }
}
