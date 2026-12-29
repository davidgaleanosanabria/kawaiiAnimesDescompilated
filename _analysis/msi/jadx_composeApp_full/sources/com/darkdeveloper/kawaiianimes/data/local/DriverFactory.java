package com.darkdeveloper.kawaiianimes.data.local;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.db.SqlDriver;
import co.touchlab.kermit.Logger;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: DriverFactory.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/local/DriverFactory.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005Ê\u0001\f\b\u0007\u0012\b\b\b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/local/DriverFactory;", "", "<init>", "()V", "createDriver", "Lapp/cash/sqldelight/db/SqlDriver;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DriverFactory {

    @JvmField
    private static int $stable;

    public static SqlDriver createDriver() {
        Logger log = Logger.Companion.withTag("DriverFactory");
        DesktopAppDirs desktopAppDirs = DesktopAppDirs.INSTANCE;
        return DriverFactory_desktopKt.createDesktopDriverAt(new File(DesktopAppDirs.getAppDir(), "kawaii.db"), log);
    }
}
