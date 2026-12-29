package com.darkdeveloper.kawaiianimes.data.download;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HlsDownloader.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$NativeProcessResult$userFacingError$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class HlsDownloader$NativeProcessResult$userFacingError$1 extends FunctionReferenceImpl implements Function1<String, String> {
    public static final HlsDownloader$NativeProcessResult$userFacingError$1 INSTANCE = new HlsDownloader$NativeProcessResult$userFacingError$1();

    HlsDownloader$NativeProcessResult$userFacingError$1() {
        super(1, StringsKt.class, "trim", "trim(Ljava/lang/String;)Ljava/lang/String;", 1);
    }

    private static String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return StringsKt.trim(p0).toString();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        String str = (String) p1;
        Intrinsics.checkNotNullParameter(str, "p0");
        return StringsKt.trim(str).toString();
    }
}
