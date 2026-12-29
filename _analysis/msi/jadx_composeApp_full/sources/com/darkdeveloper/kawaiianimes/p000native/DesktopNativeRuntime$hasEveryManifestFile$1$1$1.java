package com.darkdeveloper.kawaiianimes.p000native;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DesktopNativeRuntime.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$hasEveryManifestFile$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class DesktopNativeRuntime$hasEveryManifestFile$1$1$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public static final DesktopNativeRuntime$hasEveryManifestFile$1$1$1 INSTANCE = new DesktopNativeRuntime$hasEveryManifestFile$1$1$1();

    DesktopNativeRuntime$hasEveryManifestFile$1$1$1() {
        super(1, StringsKt.class, "isNotBlank", "isNotBlank(Ljava/lang/CharSequence;)Z", 1);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        String str = (String) p1;
        Intrinsics.checkNotNullParameter(str, "p0");
        return Boolean.valueOf(!StringsKt.isBlank(str));
    }
}
