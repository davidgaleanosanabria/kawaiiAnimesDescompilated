/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.update;

import com.darkdeveloper.kawaiianimes.data.update.UpdateInstallState;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller_desktopKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdatePlatform;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0006\u001a\f\u0010\u0007\u001a\u0004\u0018\u00010\u0004*\u00020\u0006\u00a8\u0006\b"}, d2={"acceptsInstaller", "", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdatePlatform;", "url", "", "buttonText", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "message", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nUpdateInstaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateInstaller.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateInstallerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
public final class UpdateInstallerKt {
    /*
     * WARNING - void declaration
     */
    public static final boolean acceptsInstaller(UpdatePlatform $this$acceptsInstaller, String url) {
        UpdatePlatform updatePlatform;
        Intrinsics.checkNotNullParameter((Object)((Object)$this$acceptsInstaller), (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        String string2 = StringsKt.substringBefore$default((String)StringsKt.substringBefore$default((String)url, (char)'?', null, (int)2, null), (char)'#', null, (int)2, null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        String path = string2;
        switch (WhenMappings.$EnumSwitchMapping$0[updatePlatform.ordinal()]) {
            case 1: {
                void var2_2;
                return StringsKt.endsWith$default((String)var2_2, (String)".apk", (boolean)false, (int)2, null);
            }
            case 2: 
            case 3: 
            case 4: {
                return false;
            }
            case 5: {
                void var1_1;
                return StringsKt.startsWith$default((String)url, (String)"https://apps.apple.com/", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)url, (String)"itms-apps://", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)var1_1, (String)"https://testflight.apple.com/", (boolean)false, (int)2, null);
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String buttonText(UpdateInstallState $this$buttonText) {
        UpdateInstallState updateInstallState;
        Intrinsics.checkNotNullParameter((Object)$this$buttonText, (String)"<this>");
        if (Intrinsics.areEqual((Object)updateInstallState, (Object)UpdateInstallState.PermissionRequired.INSTANCE)) {
            return "Permitir instalaci\u00f3n";
        }
        if (Intrinsics.areEqual((Object)updateInstallState, (Object)UpdateInstallState.ReadyToInstall.INSTANCE)) {
            return "Instalar actualizaci\u00f3n";
        }
        if (Intrinsics.areEqual((Object)updateInstallState, (Object)UpdateInstallState.InstallerOpened.INSTANCE)) {
            if (UpdateInstaller_desktopKt.getUpdatePlatform() == UpdatePlatform.IOS) {
                return "Volver a abrir actualizaci\u00f3n";
            }
            return "Volver a abrir instalador";
        }
        if (updateInstallState instanceof UpdateInstallState.Downloading) {
            return "Descargando\u2026";
        }
        if (updateInstallState instanceof UpdateInstallState.Error) {
            return "Reintentar descarga";
        }
        if (Intrinsics.areEqual((Object)updateInstallState, (Object)UpdateInstallState.Idle.INSTANCE)) {
            if (UpdateInstaller_desktopKt.getUpdatePlatform() == UpdatePlatform.IOS) {
                return "Abrir actualizaci\u00f3n";
            }
            return "Descargar actualizaci\u00f3n";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String message(UpdateInstallState $this$message) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)$this$message, (String)"<this>");
        UpdateInstallState updateInstallState = $this$message;
        if (Intrinsics.areEqual((Object)updateInstallState, (Object)UpdateInstallState.PermissionRequired.INSTANCE)) {
            return "Permite que esta app instale actualizaciones. Al volver, la descarga continuar\u00e1.";
        }
        if (Intrinsics.areEqual((Object)updateInstallState, (Object)UpdateInstallState.ReadyToInstall.INSTANCE)) {
            return "La descarga est\u00e1 lista. Confirma la instalaci\u00f3n para actualizar.";
        }
        if (Intrinsics.areEqual((Object)updateInstallState, (Object)UpdateInstallState.InstallerOpened.INSTANCE)) {
            if (UpdateInstaller_desktopKt.getUpdatePlatform() == UpdatePlatform.IOS) {
                return "Completa la actualizaci\u00f3n en App Store o TestFlight.";
            }
            return "Confirma la instalaci\u00f3n en la ventana del sistema. Si la cancelaste, puedes abrirla de nuevo.";
        }
        if (updateInstallState instanceof UpdateInstallState.Error) {
            return ((UpdateInstallState.Error)$this$message).getMessage();
        }
        if (updateInstallState instanceof UpdateInstallState.Downloading) {
            int n;
            UpdateInstallState updateInstallState2;
            object = ((UpdateInstallState.Downloading)updateInstallState2).getProgress();
            if (object == null || (object = "Descargando actualizaci\u00f3n: " + (n = ((Number)object).intValue()) + "%") == null) {
                return "Descargando actualizaci\u00f3n\u2026";
            }
        } else {
            if (Intrinsics.areEqual((Object)updateInstallState, (Object)UpdateInstallState.Idle.INSTANCE)) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        return object;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[UpdatePlatform.values().length];
            try {
                nArray[UpdatePlatform.ANDROID.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UpdatePlatform.WINDOWS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UpdatePlatform.MACOS.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UpdatePlatform.LINUX.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UpdatePlatform.IOS.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

