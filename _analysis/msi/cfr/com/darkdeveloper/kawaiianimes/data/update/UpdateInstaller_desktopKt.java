/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.platform.UriHandler
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.data.update;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstallState;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller_desktopKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdatePlatform;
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

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u0011\u0010\u0002\u001a\u00020\u0003H\u0007b\u0002\b\u0005\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0006"}, d2={"getUpdatePlatform", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdatePlatform;", "rememberUpdateInstaller", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstaller;", "(Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstaller;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nUpdateInstaller.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateInstaller.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateInstaller_desktopKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,33:1\n75#2:34\n1047#3,6:35\n*S KotlinDebug\n*F\n+ 1 UpdateInstaller.desktop.kt\ncom/darkdeveloper/kawaiianimes/data/update/UpdateInstaller_desktopKt\n*L\n20#1:34\n21#1:35,6\n*E\n"})
public final class UpdateInstaller_desktopKt {
    public static final UpdatePlatform getUpdatePlatform() {
        switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.INSTANCE.getOperatingSystem().ordinal()]) {
            case 1: {
                return UpdatePlatform.WINDOWS;
            }
            case 2: {
                return UpdatePlatform.MACOS;
            }
        }
        return UpdatePlatform.LINUX;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-1035443065, startOffset=754, endOffset=1338)
    public static final UpdateInstaller rememberUpdateInstaller(Composer $composer, int $changed2) {
        void v0;
        rememberUpdateInstaller.1.1 var1_4;
        void $this$cache$iv;
        Object this_$iv;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1035443065, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.data.update.rememberUpdateInstaller (UpdateInstaller.desktop.kt:18)");
        }
        CompositionLocal $changed2 = (CompositionLocal)CompositionLocalsKt.getLocalUriHandler();
        Object object = $composer;
        this_$iv = object.consume((CompositionLocal)this_$iv);
        UriHandler uriHandler = (UriHandler)this_$iv;
        object = $composer;
        boolean invalid$iv = $composer.changed((Object)uriHandler);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            void var0_2;
            MutableStateFlow currentState = StateFlowKt.MutableStateFlow((Object)UpdateInstallState.Idle.INSTANCE);
            UpdateInstaller value$iv = new UpdateInstaller((MutableStateFlow<UpdateInstallState>)currentState, (UriHandler)var1_4){
                private final StateFlow<UpdateInstallState> state;
                private /* synthetic */ MutableStateFlow<UpdateInstallState> $currentState;
                private /* synthetic */ UriHandler $uriHandler;
                {
                    void var1_1;
                    void var2_2;
                    this.$currentState = $currentState;
                    this.$uriHandler = var2_2;
                    this.state = FlowKt.asStateFlow((MutableStateFlow)var1_1);
                }

                public final StateFlow<UpdateInstallState> getState() {
                    return this.state;
                }

                public final void start(String url) {
                    Object object;
                    Intrinsics.checkNotNullParameter((Object)url, (String)"url");
                    Object object2 = this;
                    MutableStateFlow<UpdateInstallState> mutableStateFlow = this.$uriHandler;
                    try {
                        mutableStateFlow.openUri((String)object);
                        object = Result.constructor-impl((Object)Unit.INSTANCE);
                    }
                    catch (Throwable throwable) {
                        object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
                    }
                    object2 = object;
                    mutableStateFlow = this.$currentState;
                    if (Result.exceptionOrNull-impl((Object)object2) != null) {
                        mutableStateFlow.setValue((Object)new UpdateInstallState.Error("No se pudo abrir la p\u00e1gina de descarga."));
                    }
                }
            };
            object.updateRememberedValue((Object)value$iv);
            v0 = var0_2;
        } else {
            void var3_6;
            v0 = var3_6;
        }
        object = v0;
        var1_4 = object;
        return (UpdateInstaller)object;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DesktopOperatingSystem.values().length];
            try {
                nArray[DesktopOperatingSystem.WINDOWS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.MACOS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

