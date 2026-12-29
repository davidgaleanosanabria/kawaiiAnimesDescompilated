package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.MutableState;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import io.github.vinceglb.filekit.FileKit;
import io.github.vinceglb.filekit.PlatformFile;
import io.github.vinceglb.filekit.PlatformFile_nonWebKt;
import io.github.vinceglb.filekit.dialogs.FileKitDialogSettings;
import io.github.vinceglb.filekit.dialogs.FileKitKt;
import io.github.vinceglb.filekit.dialogs.FileKitType;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileScreenKt$SharedProfileScreen$chooseAvatar$1$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "ProfileScreen.kt", l = {140, 142}, nl = {141, 143}, i = {1}, s = {"L$0"}, n = {"file"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreenKt$SharedProfileScreen$chooseAvatar$1$1$1", v = 2)
@SourceDebugExtension({"SMAP\nProfileScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileScreenKt$SharedProfileScreen$chooseAvatar$1$1$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,1824:1\n71#2,2:1825\n73#2:1836\n71#2,2:1837\n73#2:1848\n133#2,2:1849\n135#2:1860\n164#2,2:1861\n166#2:1872\n31#3,9:1827\n31#3,9:1839\n31#3,9:1851\n31#3,9:1863\n*S KotlinDebug\n*F\n+ 1 ProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileScreenKt$SharedProfileScreen$chooseAvatar$1$1$1\n*L\n139#1:1825,2\n139#1:1836\n143#1:1837,2\n143#1:1848\n146#1:1849,2\n146#1:1860\n151#1:1861,2\n151#1:1872\n139#1:1827,9\n143#1:1839,9\n146#1:1851,9\n151#1:1863,9\n*E\n"})
final class ProfileScreenKt$SharedProfileScreen$chooseAvatar$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    private int label;
    private /* synthetic */ Logger $log;
    private /* synthetic */ ProfileViewModel $viewModel;
    private /* synthetic */ MutableState<Boolean> $showAvatarPickerError$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProfileScreenKt$SharedProfileScreen$chooseAvatar$1$1$1(Logger $log, ProfileViewModel $viewModel, MutableState<Boolean> mutableState, Continuation<? super ProfileScreenKt$SharedProfileScreen$chooseAvatar$1$1$1> continuation) {
        super(2, continuation);
        this.$log = $log;
        this.$viewModel = $viewModel;
        this.$showAvatarPickerError$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new ProfileScreenKt$SharedProfileScreen$chooseAvatar$1$1$1(this.$log, this.$viewModel, this.$showAvatarPickerError$delegate, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x007a A[Catch: CancellationException -> 0x0107, Exception -> 0x010a, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0107, Exception -> 0x010a, blocks: (B:5:0x0028, B:11:0x0072, B:13:0x007a, B:20:0x00a3, B:22:0x00cd, B:23:0x00d5, B:24:0x00e0, B:10:0x006d, B:19:0x009e), top: B:37:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0094  */
    /* JADX WARN: Code duplicated, block: B:22:0x00cd A[Catch: CancellationException -> 0x0107, Exception -> 0x010a, TryCatch #2 {CancellationException -> 0x0107, Exception -> 0x010a, blocks: (B:5:0x0028, B:11:0x0072, B:13:0x007a, B:20:0x00a3, B:22:0x00cd, B:23:0x00d5, B:24:0x00e0, B:10:0x006d, B:19:0x009e), top: B:37:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00e0 A[Catch: CancellationException -> 0x0107, Exception -> 0x010a, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0107, Exception -> 0x010a, blocks: (B:5:0x0028, B:11:0x0072, B:13:0x007a, B:20:0x00a3, B:22:0x00cd, B:23:0x00d5, B:24:0x00e0, B:10:0x006d, B:19:0x009e), top: B:37:0x0008 }] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int, java.lang.Throwable] */
    public final Object invokeSuspend(Object $result) {
        Object bytes;
        Object objOpenFilePicker$default;
        byte[] bytes2;
        BaseLogger this_$iv$iv;
        PlatformFile file;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r0 = this.label;
        try {
            switch (r0) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    BaseLogger baseLogger = this.$log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv2 = baseLogger;
                    this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    this.label = 1;
                    objOpenFilePicker$default = FileKitKt.openFilePicker$default(FileKit.INSTANCE, FileKitType.Image.INSTANCE, (PlatformFile) null, (FileKitDialogSettings) null, (Continuation) this, 6, (Object) null);
                    if (objOpenFilePicker$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    file = (PlatformFile) objOpenFilePicker$default;
                    if (file != null) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(file);
                        this.label = 2;
                        bytes = PlatformFile_nonWebKt.readBytes(file, (Continuation) this);
                        if (bytes == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bytes2 = (byte[]) bytes;
                        BaseLogger baseLogger2 = this.$log;
                        baseLogger2.getTag();
                        this_$iv$iv = baseLogger2;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                            String str = "File selected, bytes=" + bytes2.length;
                        }
                        this.$viewModel.updateAvatar(bytes2);
                    } else {
                        BaseLogger baseLogger3 = this.$log;
                        baseLogger3.getTag();
                        BaseLogger this_$iv$iv3 = baseLogger3;
                        this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Warn);
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objOpenFilePicker$default = $result;
                    file = (PlatformFile) objOpenFilePicker$default;
                    if (file != null) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(file);
                        this.label = 2;
                        bytes = PlatformFile_nonWebKt.readBytes(file, (Continuation) this);
                        if (bytes == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bytes2 = (byte[]) bytes;
                        BaseLogger baseLogger4 = this.$log;
                        baseLogger4.getTag();
                        this_$iv$iv = baseLogger4;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                            String str2 = "File selected, bytes=" + bytes2.length;
                        }
                        this.$viewModel.updateAvatar(bytes2);
                    } else {
                        BaseLogger baseLogger5 = this.$log;
                        baseLogger5.getTag();
                        BaseLogger this_$iv$iv4 = baseLogger5;
                        this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Warn);
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    bytes = $result;
                    bytes2 = (byte[]) bytes;
                    BaseLogger baseLogger6 = this.$log;
                    baseLogger6.getTag();
                    this_$iv$iv = baseLogger6;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str3 = "File selected, bytes=" + bytes2.length;
                    }
                    this.$viewModel.updateAvatar(bytes2);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw r0;
        } catch (Exception error) {
            BaseLogger baseLogger7 = this.$log;
            baseLogger7.getTag();
            BaseLogger this_$iv$iv5 = baseLogger7;
            if (this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str4 = "No se pudo seleccionar el avatar: " + Reflection.getOrCreateKotlinClass(error.getClass()).getSimpleName();
            }
            ProfileScreenKt.SharedProfileScreen$lambda$11(this.$showAvatarPickerError$delegate, true);
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
