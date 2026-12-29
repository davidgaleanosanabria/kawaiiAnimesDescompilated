package com.darkdeveloper.kawaiianimes.data.update;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UpdateInstaller.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInstallerKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0006\u001a\f\u0010\u0007\u001a\u0004\u0018\u00010\u0004*\u00020\u0006¨\u0006\b"}, d2 = {"acceptsInstaller", "", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdatePlatform;", "url", "", "buttonText", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "message", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nUpdateInstaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateInstaller.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateInstallerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
public final class UpdateInstallerKt {

    /* JADX INFO: compiled from: UpdateInstaller.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInstallerKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UpdatePlatform.values().length];
            try {
                iArr[UpdatePlatform.ANDROID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UpdatePlatform.WINDOWS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UpdatePlatform.MACOS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UpdatePlatform.LINUX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UpdatePlatform.IOS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean acceptsInstaller(UpdatePlatform $this$acceptsInstaller, String url) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$acceptsInstaller, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        String path = StringsKt.substringBefore$default(StringsKt.substringBefore$default(url, '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(path, "toLowerCase(...)");
        switch (WhenMappings.$EnumSwitchMapping$0[$this$acceptsInstaller.ordinal()]) {
            case 1:
                return StringsKt.endsWith$default(path, ".apk", false, 2, (Object) null);
            case 2:
            case 3:
            case 4:
                return false;
            case 5:
                return StringsKt.startsWith$default(url, "https://apps.apple.com/", false, 2, (Object) null) || StringsKt.startsWith$default(url, "itms-apps://", false, 2, (Object) null) || StringsKt.startsWith$default(url, "https://testflight.apple.com/", false, 2, (Object) null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String buttonText(UpdateInstallState $this$buttonText) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$buttonText, "<this>");
        if (Intrinsics.areEqual($this$buttonText, UpdateInstallState.PermissionRequired.INSTANCE)) {
            return "Permitir instalación";
        }
        if (Intrinsics.areEqual($this$buttonText, UpdateInstallState.ReadyToInstall.INSTANCE)) {
            return "Instalar actualización";
        }
        if (Intrinsics.areEqual($this$buttonText, UpdateInstallState.InstallerOpened.INSTANCE)) {
            return UpdateInstaller_desktopKt.getUpdatePlatform() == UpdatePlatform.IOS ? "Volver a abrir actualización" : "Volver a abrir instalador";
        }
        if ($this$buttonText instanceof UpdateInstallState.Downloading) {
            return "Descargando…";
        }
        if ($this$buttonText instanceof UpdateInstallState.Error) {
            return "Reintentar descarga";
        }
        if (Intrinsics.areEqual($this$buttonText, UpdateInstallState.Idle.INSTANCE)) {
            return UpdateInstaller_desktopKt.getUpdatePlatform() == UpdatePlatform.IOS ? "Abrir actualización" : "Descargar actualización";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String message(UpdateInstallState $this$message) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$message, "<this>");
        if (Intrinsics.areEqual($this$message, UpdateInstallState.PermissionRequired.INSTANCE)) {
            return "Permite que esta app instale actualizaciones. Al volver, la descarga continuará.";
        }
        if (Intrinsics.areEqual($this$message, UpdateInstallState.ReadyToInstall.INSTANCE)) {
            return "La descarga está lista. Confirma la instalación para actualizar.";
        }
        if (Intrinsics.areEqual($this$message, UpdateInstallState.InstallerOpened.INSTANCE)) {
            return UpdateInstaller_desktopKt.getUpdatePlatform() == UpdatePlatform.IOS ? "Completa la actualización en App Store o TestFlight." : "Confirma la instalación en la ventana del sistema. Si la cancelaste, puedes abrirla de nuevo.";
        }
        if ($this$message instanceof UpdateInstallState.Error) {
            return ((UpdateInstallState.Error) $this$message).getMessage();
        }
        if (!($this$message instanceof UpdateInstallState.Downloading)) {
            if (Intrinsics.areEqual($this$message, UpdateInstallState.Idle.INSTANCE)) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        Integer progress = ((UpdateInstallState.Downloading) $this$message).getProgress();
        if (progress == null) {
            return "Descargando actualización…";
        }
        String str = "Descargando actualización: " + progress.intValue() + "%";
        return str == null ? "Descargando actualización…" : str;
    }
}
