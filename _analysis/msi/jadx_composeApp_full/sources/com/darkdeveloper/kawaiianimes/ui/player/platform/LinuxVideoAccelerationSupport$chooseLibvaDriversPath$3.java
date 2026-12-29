package com.darkdeveloper.kawaiianimes.ui.player.platform;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinuxVideoAccelerationSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$chooseLibvaDriversPath$3.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final /* synthetic */ class LinuxVideoAccelerationSupport$chooseLibvaDriversPath$3 extends FunctionReferenceImpl implements Function1<File, Boolean> {
    public static final LinuxVideoAccelerationSupport$chooseLibvaDriversPath$3 INSTANCE = new LinuxVideoAccelerationSupport$chooseLibvaDriversPath$3();

    LinuxVideoAccelerationSupport$chooseLibvaDriversPath$3() {
        super(1, File.class, "isDirectory", "isDirectory()Z", 0);
    }

    private static Boolean invoke(File p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.isDirectory());
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        File file = (File) p1;
        Intrinsics.checkNotNullParameter(file, "p0");
        return Boolean.valueOf(file.isDirectory());
    }
}
