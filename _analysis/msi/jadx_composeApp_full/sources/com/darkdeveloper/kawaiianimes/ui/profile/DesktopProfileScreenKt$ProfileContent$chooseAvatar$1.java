package com.darkdeveloper.kawaiianimes.ui.profile;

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

/* JADX INFO: compiled from: DesktopProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt$ProfileContent$chooseAvatar$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopProfileScreen.kt", l = {122, 122}, nl = {360, 122}, i = {1}, s = {"L$0"}, n = {"it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.profile.DesktopProfileScreenKt$ProfileContent$chooseAvatar$1", v = 2)
@SourceDebugExtension({"SMAP\nDesktopProfileScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt$ProfileContent$chooseAvatar$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,359:1\n1#2:360\n164#3,2:361\n166#3:372\n31#4,9:363\n*S KotlinDebug\n*F\n+ 1 DesktopProfileScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/DesktopProfileScreenKt$ProfileContent$chooseAvatar$1\n*L\n126#1:361,2\n126#1:372\n126#1:363,9\n*E\n"})
final class DesktopProfileScreenKt$ProfileContent$chooseAvatar$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    private ProfileViewModel L$1$5f790d9c;
    private int label;
    private /* synthetic */ ProfileViewModel $viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopProfileScreenKt$ProfileContent$chooseAvatar$1(ProfileViewModel $viewModel, Continuation<? super DesktopProfileScreenKt$ProfileContent$chooseAvatar$1> continuation) {
        super(2, continuation);
        this.$viewModel = $viewModel;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopProfileScreenKt$ProfileContent$chooseAvatar$1(this.$viewModel, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0055 A[Catch: CancellationException -> 0x00a1, Exception -> 0x00a4, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00a1, Exception -> 0x00a4, blocks: (B:5:0x0028, B:11:0x004e, B:13:0x0055, B:20:0x0092, B:10:0x0049, B:19:0x008d), top: B:33:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x007b  */
    /* JADX WARN: Code duplicated, block: B:21:0x009d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v32, types: [com.darkdeveloper.kawaiianimes.ui.profile.ProfileViewModel] */
    public final Object invokeSuspend(Object $result) {
        ProfileViewModel profileViewModel;
        Object bytes;
        Object objOpenFilePicker$default;
        PlatformFile platformFile;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r0 = this.label;
        try {
            switch (r0) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objOpenFilePicker$default = FileKitKt.openFilePicker$default(FileKit.INSTANCE, FileKitType.Image.INSTANCE, (PlatformFile) null, (FileKitDialogSettings) null, (Continuation) this, 6, (Object) null);
                    if (objOpenFilePicker$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    platformFile = (PlatformFile) objOpenFilePicker$default;
                    if (platformFile != null) {
                        profileViewModel = this.$viewModel;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(platformFile);
                        this.L$1$5f790d9c = profileViewModel;
                        this.label = 2;
                        bytes = PlatformFile_nonWebKt.readBytes(platformFile, this);
                        if (bytes == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Object obj = bytes;
                        r0 = profileViewModel;
                        r0.updateAvatar((byte[]) obj);
                        break;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objOpenFilePicker$default = $result;
                    platformFile = (PlatformFile) objOpenFilePicker$default;
                    if (platformFile != null) {
                        profileViewModel = this.$viewModel;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(platformFile);
                        this.L$1$5f790d9c = profileViewModel;
                        this.label = 2;
                        bytes = PlatformFile_nonWebKt.readBytes(platformFile, this);
                        if (bytes == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Object obj2 = bytes;
                        r0 = profileViewModel;
                        r0.updateAvatar((byte[]) obj2);
                        break;
                    }
                    return Unit.INSTANCE;
                case 2:
                    profileViewModel = this.L$1$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    bytes = $result;
                    Object obj3 = bytes;
                    r0 = profileViewModel;
                    r0.updateAvatar((byte[]) obj3);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw r0;
        } catch (Exception error) {
            BaseLogger baseLoggerWithTag = Logger.Companion.withTag("Avatar");
            baseLoggerWithTag.getTag();
            BaseLogger this_$iv$iv = baseLoggerWithTag;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str = "No se pudo seleccionar el avatar: " + Reflection.getOrCreateKotlinClass(error.getClass()).getSimpleName();
            }
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
