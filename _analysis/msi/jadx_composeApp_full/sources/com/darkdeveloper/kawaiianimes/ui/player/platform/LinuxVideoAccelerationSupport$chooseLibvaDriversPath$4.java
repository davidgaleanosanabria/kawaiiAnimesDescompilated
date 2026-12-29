package com.darkdeveloper.kawaiianimes.ui.player.platform;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinuxVideoAccelerationSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$chooseLibvaDriversPath$4.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class LinuxVideoAccelerationSupport$chooseLibvaDriversPath$4 extends FunctionReferenceImpl implements Function1<File, String> {
    public static final LinuxVideoAccelerationSupport$chooseLibvaDriversPath$4 INSTANCE = new LinuxVideoAccelerationSupport$chooseLibvaDriversPath$4();

    LinuxVideoAccelerationSupport$chooseLibvaDriversPath$4() {
        super(1, File.class, "getAbsolutePath", "getAbsolutePath()Ljava/lang/String;", 0);
    }

    private static String invoke(File p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return p0.getAbsolutePath();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        File file = (File) p1;
        Intrinsics.checkNotNullParameter(file, "p0");
        return file.getAbsolutePath();
    }
}
