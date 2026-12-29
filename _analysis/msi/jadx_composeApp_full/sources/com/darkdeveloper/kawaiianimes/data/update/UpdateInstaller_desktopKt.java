package com.darkdeveloper.kawaiianimes.data.update;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: UpdateInstaller.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInstaller_desktopKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u0011\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u0005¢\u0006\u0002\u0010\u0004¨\u0006\u0006"}, d2 = {"getUpdatePlatform", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdatePlatform;", "rememberUpdateInstaller", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstaller;", "(Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstaller;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nUpdateInstaller.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateInstaller.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateInstaller_desktopKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,33:1\n75#2:34\n1047#3,6:35\n*S KotlinDebug\n*F\n+ 1 UpdateInstaller.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateInstaller_desktopKt\n*L\n20#1:34\n21#1:35,6\n*E\n"})
public final class UpdateInstaller_desktopKt {

    /* JADX INFO: compiled from: UpdateInstaller.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/update/UpdateInstaller_desktopKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesktopOperatingSystem.values().length];
            try {
                iArr[DesktopOperatingSystem.WINDOWS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopOperatingSystem.MACOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final UpdatePlatform getUpdatePlatform() {
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.getOperatingSystem().ordinal()]) {
            case 1:
                return UpdatePlatform.WINDOWS;
            case 2:
                return UpdatePlatform.MACOS;
            default:
                return UpdatePlatform.LINUX;
        }
    }

    @FunctionKeyMeta(key = -1035443065, startOffset = 754, endOffset = 1338)
    @Composable
    public static final UpdateInstaller rememberUpdateInstaller(Composer $composer, int $changed) {
        Object obj;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1035443065, 0, -1, "com.darkdeveloper.kawaiianimes.data.update.rememberUpdateInstaller (UpdateInstaller.desktop.kt:18)");
        }
        CompositionLocal this_$iv = CompositionLocalsKt.getLocalUriHandler();
        final UriHandler uriHandler = (UriHandler) $composer.consume(this_$iv);
        boolean invalid$iv = $composer.changed(uriHandler);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            final MutableStateFlow currentState = StateFlowKt.MutableStateFlow(UpdateInstallState.Idle.INSTANCE);
            Object value$iv = new UpdateInstaller(currentState, uriHandler) { // from class: com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller_desktopKt$rememberUpdateInstaller$1$1
                private final StateFlow<UpdateInstallState> state;
                private /* synthetic */ MutableStateFlow<UpdateInstallState> $currentState;
                private /* synthetic */ UriHandler $uriHandler;

                {
                    this.$currentState = currentState;
                    this.$uriHandler = uriHandler;
                    this.state = FlowKt.asStateFlow(currentState);
                }

                @Override // com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller
                public final StateFlow<UpdateInstallState> getState() {
                    return this.state;
                }

                @Override // com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller
                public final void start(String url) {
                    Object obj2;
                    Intrinsics.checkNotNullParameter(url, "url");
                    UriHandler uriHandler2 = this.$uriHandler;
                    try {
                        Result.Companion companion = Result.Companion;
                        UpdateInstaller_desktopKt$rememberUpdateInstaller$1$1 updateInstaller_desktopKt$rememberUpdateInstaller$1$1 = this;
                        uriHandler2.openUri(url);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    MutableStateFlow<UpdateInstallState> mutableStateFlow = this.$currentState;
                    if (Result.exceptionOrNull-impl(obj2) != null) {
                        mutableStateFlow.setValue(new UpdateInstallState.Error("No se pudo abrir la página de descarga."));
                    }
                }
            };
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        return (UpdateInstaller_desktopKt$rememberUpdateInstaller$1$1) obj;
    }
}
