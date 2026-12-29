package com.darkdeveloper.kawaiianimes.data.download;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HlsDownloader.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$NativeProcessResult$userFacingError$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class HlsDownloader$NativeProcessResult$userFacingError$2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public static final HlsDownloader$NativeProcessResult$userFacingError$2 INSTANCE = new HlsDownloader$NativeProcessResult$userFacingError$2();

    HlsDownloader$NativeProcessResult$userFacingError$2() {
        super(1, StringsKt.class, "isNotEmpty", "isNotEmpty(Ljava/lang/CharSequence;)Z", 1);
    }

    private static Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.length() > 0);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        String str = (String) p1;
        Intrinsics.checkNotNullParameter(str, "p0");
        return Boolean.valueOf(str.length() > 0);
    }
}
