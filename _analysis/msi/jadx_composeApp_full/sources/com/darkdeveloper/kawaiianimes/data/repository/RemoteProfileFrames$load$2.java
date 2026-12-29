package com.darkdeveloper.kawaiianimes.data.repository;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.model.RemoteProfileFrameIdsKt;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import okio.BufferedSource;
import okio.ByteString;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* JADX INFO: compiled from: RemoteProfileFrames.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames$load$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/data/repository/LocalProfileFrame;", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "RemoteProfileFrames.kt", l = {153, 99, 101}, nl = {154, 100, 102}, i = {0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$0", "L$3", "L$4", "L$5", "L$0", "L$3", "L$4", "L$5", "L$6", "L$7"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "image", "metadata", "previous", "$this$withLock_u24default$iv", "image", "metadata", "previous", "raw", "descriptor"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames$load$2", v = 2)
@SourceDebugExtension({"SMAP\nRemoteProfileFrames.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteProfileFrames.kt\ncom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames$load$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Okio.kt\nokio/Okio__OkioKt\n+ 5 FileSystem.kt\nokio/FileSystem\n+ 6 Logger.kt\nco/touchlab/kermit/Logger\n+ 7 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n117#2,7:149\n125#2,2:218\n1#3:156\n73#4:157\n59#4,4:159\n67#4,10:164\n63#4,3:174\n78#4,3:177\n73#4:180\n59#4,4:182\n67#4,10:187\n63#4,3:197\n78#4,3:200\n73#5:158\n74#5:163\n73#5:181\n74#5:186\n102#6,2:203\n104#6:214\n31#7,9:205\n777#8:215\n873#8,2:216\n*S KotlinDebug\n*F\n+ 1 RemoteProfileFrames.kt\ncom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames$load$2\n*L\n84#1:149,7\n84#1:218,2\n90#1:157\n90#1:159,4\n90#1:164,10\n90#1:174,3\n90#1:177,3\n95#1:180\n95#1:182,4\n95#1:187,10\n95#1:197,3\n95#1:200,3\n90#1:158\n90#1:163\n95#1:181\n95#1:186\n106#1:203,2\n106#1:214\n106#1:205,9\n109#1:215\n109#1:216,2\n*E\n"})
final class RemoteProfileFrames$load$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LocalProfileFrame>, Object> {
    private Mutex L$0$5f790d9c;
    private RemoteProfileFrames L$1$5f790d9c;
    private Object L$2;
    private Path L$3$5f790d9c;
    private Path L$4$5f790d9c;
    private Object L$5;
    private Object L$6;
    private RemoteFrameManifest L$7$5f790d9c;
    private int label;
    private /* synthetic */ String $id;
    private /* synthetic */ RemoteProfileFrames this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RemoteProfileFrames$load$2(String $id, RemoteProfileFrames $receiver, Continuation<? super RemoteProfileFrames$load$2> continuation) {
        super(2, continuation);
        this.$id = $id;
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new RemoteProfileFrames$load$2(this.$id, this.this$0, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super LocalProfileFrame> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0355  */
    /* JADX WARN: Code duplicated, block: B:111:0x03b0 A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:116:0x03d4 A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x03de A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0424 A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0467 A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x0208 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x047d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x045d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:16:0x00c2 A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:20:0x00f3 A[Catch: Exception -> 0x0194, all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0131  */
    /* JADX WARN: Code duplicated, block: B:47:0x0183 A[Catch: Exception -> 0x0194, all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0184 A[Catch: Exception -> 0x0194, all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x019e A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01ab A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d4 A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0210  */
    /* JADX WARN: Code duplicated, block: B:91:0x0261 A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0262 A[Catch: all -> 0x04d0, TryCatch #0 {all -> 0x04d0, blocks: (B:13:0x00a2, B:16:0x00c2, B:17:0x00e3, B:53:0x019e, B:55:0x01ab, B:64:0x01d4, B:65:0x01f0, B:69:0x0208, B:91:0x0261, B:92:0x0262, B:122:0x0430, B:123:0x045d, B:125:0x0467, B:127:0x047d, B:128:0x048a, B:77:0x0229, B:80:0x0237, B:84:0x0248, B:88:0x0256, B:58:0x01be, B:95:0x027b, B:102:0x02f6, B:109:0x03a2, B:111:0x03b0, B:116:0x03d4, B:117:0x03dd, B:118:0x03de, B:120:0x0424, B:20:0x00f3, B:21:0x0113, B:25:0x0129, B:47:0x0183, B:48:0x0184, B:33:0x014a, B:36:0x0158, B:40:0x0169, B:44:0x0178, B:101:0x02f1, B:108:0x039d), top: B:138:0x0009, inners: #1, #4, #7 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0276  */
    /* JADX WARN: Code duplicated, block: B:98:0x02ba  */
    public final Object invokeSuspend(Object $result) {
        RemoteFrameManifest descriptor;
        byte[] raw;
        Path metadata;
        Path image;
        String str;
        RemoteProfileFrames remoteProfileFrames;
        Mutex $this$withLock_u24default$iv;
        Object objFetch;
        RemoteFrameManifest previous;
        Object objFetch2;
        byte[] bytes;
        boolean z;
        BaseLogger this_$iv$iv;
        RemoteFrameManifest remoteFrameManifest;
        Collection destination$iv$iv;
        LocalProfileFrame localProfileFrame;
        RemoteFrameManifest remoteFrameManifest2;
        RemoteFrameManifest remoteFrameManifest3;
        FileMetadata fileMetadataMetadataOrNull;
        boolean z2;
        ByteString byteString;
        ByteString byteString2;
        ByteString byteString3;
        ByteString byteString4;
        ByteString byteString5;
        RemoteProfileFrames remoteProfileFrames2;
        String str2;
        BufferedSource bufferedSource;
        BufferedSource utf8;
        BufferedSource bufferedSource2;
        BufferedSource bufferedSource3;
        BufferedSource bufferedSource4;
        RemoteFrameManifest remoteFrameManifestAccess$parseManifest;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(this.$id)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    $this$withLock_u24default$iv = this.this$0.mutex;
                    remoteProfileFrames = this.this$0;
                    str = this.$id;
                    this.L$0$5f790d9c = $this$withLock_u24default$iv;
                    this.L$1$5f790d9c = remoteProfileFrames;
                    this.L$2 = str;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    localProfileFrame = (LocalProfileFrame) ((Map) remoteProfileFrames.available.getValue()).get(str);
                    if (localProfileFrame != null) {
                        image = remoteProfileFrames.folder.resolve(str + ".webp");
                        metadata = remoteProfileFrames.folder.resolve(str + ".json");
                        try {
                            if (remoteProfileFrames.files.exists(metadata)) {
                                remoteProfileFrames2 = remoteProfileFrames;
                                str2 = str;
                                FileSystem this_$iv = remoteProfileFrames.files;
                                bufferedSource = (Closeable) Okio.buffer(this_$iv.source(metadata));
                                utf8 = null;
                                BufferedSource bufferedSource5 = null;
                                try {
                                    utf8 = bufferedSource.readUtf8();
                                    bufferedSource2 = utf8;
                                    if (bufferedSource != null) {
                                        try {
                                            bufferedSource.close();
                                        } catch (Throwable th) {
                                            bufferedSource5 = bufferedSource;
                                        }
                                        break;
                                    }
                                } catch (Throwable th2) {
                                    bufferedSource5 = utf8;
                                    bufferedSource2 = null;
                                    if (bufferedSource != null) {
                                        try {
                                            bufferedSource.close();
                                        } catch (Throwable t$iv$iv) {
                                            ExceptionsKt.addSuppressed(bufferedSource5, t$iv$iv);
                                        }
                                        break;
                                    }
                                }
                                bufferedSource3 = bufferedSource2;
                                bufferedSource4 = bufferedSource5;
                                if (bufferedSource4 != null) {
                                    throw bufferedSource4;
                                }
                                remoteFrameManifestAccess$parseManifest = RemoteProfileFrames.access$parseManifest(remoteProfileFrames2, str2, bufferedSource3);
                            } else {
                                remoteFrameManifestAccess$parseManifest = null;
                            }
                            remoteFrameManifest2 = remoteFrameManifestAccess$parseManifest;
                        } catch (Exception unused) {
                            remoteFrameManifest2 = null;
                        }
                        remoteFrameManifest3 = remoteFrameManifest2;
                        previous = remoteFrameManifest3;
                        if (remoteFrameManifest3 != null) {
                            fileMetadataMetadataOrNull = remoteProfileFrames.files.metadataOrNull(image);
                            if (fileMetadataMetadataOrNull != null) {
                                Long size = fileMetadataMetadataOrNull.getSize();
                                z2 = size == null && size.longValue() == ((long) previous.getBytes());
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                FileSystem this_$iv2 = remoteProfileFrames.files;
                                byteString = (Closeable) Okio.buffer(this_$iv2.source(image));
                                byteString2 = null;
                                ByteString byteString6 = null;
                                try {
                                    try {
                                        byteString2 = ((BufferedSource) byteString).readByteString();
                                        byteString3 = byteString2;
                                        if (byteString != null) {
                                            try {
                                                byteString.close();
                                            } catch (Throwable th3) {
                                                byteString6 = byteString;
                                            }
                                            break;
                                        }
                                    } catch (Throwable th4) {
                                        if (byteString != null) {
                                            try {
                                                byteString.close();
                                                break;
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                        throw th4;
                                    }
                                } catch (Throwable th5) {
                                    byteString6 = byteString2;
                                    byteString3 = null;
                                    if (byteString != null) {
                                        try {
                                            byteString.close();
                                        } catch (Throwable t$iv$iv2) {
                                            ExceptionsKt.addSuppressed(byteString6, t$iv$iv2);
                                        }
                                        break;
                                    }
                                }
                                byteString4 = byteString3;
                                byteString5 = byteString6;
                                if (byteString5 != null) {
                                    throw byteString5;
                                }
                                if (Intrinsics.areEqual(byteString4.sha256().hex(), previous.getSha256())) {
                                    remoteFrameManifest = previous;
                                }
                                RemoteFrameManifest manifest = remoteFrameManifest;
                                Path path = image;
                                Iterable $this$filter$iv = CollectionsKt.take(manifest.getEffects(), 12);
                                destination$iv$iv = new ArrayList();
                                for (Object element$iv$iv : $this$filter$iv) {
                                    if (((RemoteFrameEffect) element$iv$iv).isSupported()) {
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                }
                                LocalProfileFrame it = new LocalProfileFrame(path, (List) destination$iv$iv);
                                remoteProfileFrames.available.setValue(MapsKt.plus((Map) remoteProfileFrames.available.getValue(), TuplesKt.to(str, it)));
                                localProfileFrame = it;
                            }
                        }
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = remoteProfileFrames;
                        this.L$2 = str;
                        this.L$3$5f790d9c = image;
                        this.L$4$5f790d9c = metadata;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(previous);
                        this.label = 2;
                        objFetch2 = remoteProfileFrames.fetch("https://apiv2.kawaiianimes.app/profile-frames/v1/" + str + "/frame.json", 8192, this);
                        if (objFetch2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        raw = (byte[]) objFetch2;
                        descriptor = RemoteProfileFrames.access$parseManifest(remoteProfileFrames, str, StringsKt.decodeToString(raw));
                        int bytes2 = descriptor.getBytes();
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = remoteProfileFrames;
                        this.L$2 = str;
                        this.L$3$5f790d9c = image;
                        this.L$4$5f790d9c = metadata;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(previous);
                        this.L$6 = raw;
                        this.L$7$5f790d9c = descriptor;
                        this.label = 3;
                        objFetch = remoteProfileFrames.fetch("https://apiv2.kawaiianimes.app/profile-frames/v1/" + str + "/frame.webp", bytes2, this);
                        if (objFetch == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bytes = (byte[]) objFetch;
                        if (bytes.length == descriptor.getBytes() || !Intrinsics.areEqual(ByteString.Companion.of$default(ByteString.Companion, bytes, 0, 0, 3, (Object) null).sha256().hex(), descriptor.getSha256())) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            throw new IllegalStateException("Check failed.");
                        }
                        remoteProfileFrames.files.createDirectories(remoteProfileFrames.folder);
                        RemoteProfileFrames.access$store(remoteProfileFrames, image, bytes);
                        RemoteProfileFrames.access$store(remoteProfileFrames, metadata, raw);
                        BaseLogger baseLogger = remoteProfileFrames.log;
                        baseLogger.getTag();
                        this_$iv$iv = baseLogger;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str3 = "Remote frame downloaded: " + str + ", " + bytes.length + " bytes";
                        }
                        remoteFrameManifest = descriptor;
                        RemoteFrameManifest manifest2 = remoteFrameManifest;
                        Path path2 = image;
                        Iterable $this$filter$iv2 = CollectionsKt.take(manifest2.getEffects(), 12);
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            if (((RemoteFrameEffect) element$iv$iv).isSupported()) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        LocalProfileFrame it2 = new LocalProfileFrame(path2, (List) destination$iv$iv);
                        remoteProfileFrames.available.setValue(MapsKt.plus((Map) remoteProfileFrames.available.getValue(), TuplesKt.to(str, it2)));
                        localProfileFrame = it2;
                    }
                    LocalProfileFrame localProfileFrame2 = localProfileFrame;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return localProfileFrame2;
                case 1:
                    str = (String) this.L$2;
                    remoteProfileFrames = this.L$1$5f790d9c;
                    $this$withLock_u24default$iv = this.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    localProfileFrame = (LocalProfileFrame) ((Map) remoteProfileFrames.available.getValue()).get(str);
                    if (localProfileFrame != null) {
                        image = remoteProfileFrames.folder.resolve(str + ".webp");
                        metadata = remoteProfileFrames.folder.resolve(str + ".json");
                        if (remoteProfileFrames.files.exists(metadata)) {
                            remoteFrameManifestAccess$parseManifest = null;
                        } else {
                            remoteProfileFrames2 = remoteProfileFrames;
                            str2 = str;
                            FileSystem this_$iv3 = remoteProfileFrames.files;
                            bufferedSource = (Closeable) Okio.buffer(this_$iv3.source(metadata));
                            utf8 = null;
                            BufferedSource bufferedSource6 = null;
                            utf8 = bufferedSource.readUtf8();
                            bufferedSource2 = utf8;
                            if (bufferedSource != null) {
                                bufferedSource.close();
                                break;
                            }
                            bufferedSource3 = bufferedSource2;
                            bufferedSource4 = bufferedSource6;
                            if (bufferedSource4 != null) {
                                throw bufferedSource4;
                            }
                            remoteFrameManifestAccess$parseManifest = RemoteProfileFrames.access$parseManifest(remoteProfileFrames2, str2, bufferedSource3);
                        }
                        remoteFrameManifest2 = remoteFrameManifestAccess$parseManifest;
                        remoteFrameManifest3 = remoteFrameManifest2;
                        previous = remoteFrameManifest3;
                        if (remoteFrameManifest3 != null) {
                            fileMetadataMetadataOrNull = remoteProfileFrames.files.metadataOrNull(image);
                            if (fileMetadataMetadataOrNull != null) {
                                Long size2 = fileMetadataMetadataOrNull.getSize();
                                if (size2 == null) {
                                }
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                FileSystem this_$iv4 = remoteProfileFrames.files;
                                byteString = (Closeable) Okio.buffer(this_$iv4.source(image));
                                byteString2 = null;
                                ByteString byteString7 = null;
                                byteString2 = ((BufferedSource) byteString).readByteString();
                                byteString3 = byteString2;
                                if (byteString != null) {
                                    byteString.close();
                                    break;
                                }
                                byteString4 = byteString3;
                                byteString5 = byteString7;
                                if (byteString5 != null) {
                                    throw byteString5;
                                }
                                if (Intrinsics.areEqual(byteString4.sha256().hex(), previous.getSha256())) {
                                    remoteFrameManifest = previous;
                                }
                                RemoteFrameManifest manifest3 = remoteFrameManifest;
                                Path path3 = image;
                                Iterable $this$filter$iv3 = CollectionsKt.take(manifest3.getEffects(), 12);
                                destination$iv$iv = new ArrayList();
                                while (r0.hasNext()) {
                                    if (((RemoteFrameEffect) element$iv$iv).isSupported()) {
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                }
                                LocalProfileFrame it3 = new LocalProfileFrame(path3, (List) destination$iv$iv);
                                remoteProfileFrames.available.setValue(MapsKt.plus((Map) remoteProfileFrames.available.getValue(), TuplesKt.to(str, it3)));
                                localProfileFrame = it3;
                            }
                        }
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = remoteProfileFrames;
                        this.L$2 = str;
                        this.L$3$5f790d9c = image;
                        this.L$4$5f790d9c = metadata;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(previous);
                        this.label = 2;
                        objFetch2 = remoteProfileFrames.fetch("https://apiv2.kawaiianimes.app/profile-frames/v1/" + str + "/frame.json", 8192, this);
                        if (objFetch2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        raw = (byte[]) objFetch2;
                        descriptor = RemoteProfileFrames.access$parseManifest(remoteProfileFrames, str, StringsKt.decodeToString(raw));
                        int bytes3 = descriptor.getBytes();
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = remoteProfileFrames;
                        this.L$2 = str;
                        this.L$3$5f790d9c = image;
                        this.L$4$5f790d9c = metadata;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(previous);
                        this.L$6 = raw;
                        this.L$7$5f790d9c = descriptor;
                        this.label = 3;
                        objFetch = remoteProfileFrames.fetch("https://apiv2.kawaiianimes.app/profile-frames/v1/" + str + "/frame.webp", bytes3, this);
                        if (objFetch == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bytes = (byte[]) objFetch;
                        if (bytes.length == descriptor.getBytes()) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            throw new IllegalStateException("Check failed.");
                        }
                        remoteProfileFrames.files.createDirectories(remoteProfileFrames.folder);
                        RemoteProfileFrames.access$store(remoteProfileFrames, image, bytes);
                        RemoteProfileFrames.access$store(remoteProfileFrames, metadata, raw);
                        BaseLogger baseLogger2 = remoteProfileFrames.log;
                        baseLogger2.getTag();
                        this_$iv$iv = baseLogger2;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str4 = "Remote frame downloaded: " + str + ", " + bytes.length + " bytes";
                        }
                        remoteFrameManifest = descriptor;
                        RemoteFrameManifest manifest4 = remoteFrameManifest;
                        Path path4 = image;
                        Iterable $this$filter$iv4 = CollectionsKt.take(manifest4.getEffects(), 12);
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            if (((RemoteFrameEffect) element$iv$iv).isSupported()) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        LocalProfileFrame it4 = new LocalProfileFrame(path4, (List) destination$iv$iv);
                        remoteProfileFrames.available.setValue(MapsKt.plus((Map) remoteProfileFrames.available.getValue(), TuplesKt.to(str, it4)));
                        localProfileFrame = it4;
                    }
                    LocalProfileFrame localProfileFrame3 = localProfileFrame;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return localProfileFrame3;
                case 2:
                    previous = (RemoteFrameManifest) this.L$5;
                    metadata = this.L$4$5f790d9c;
                    image = this.L$3$5f790d9c;
                    str = (String) this.L$2;
                    remoteProfileFrames = this.L$1$5f790d9c;
                    $this$withLock_u24default$iv = this.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objFetch2 = $result;
                    raw = (byte[]) objFetch2;
                    descriptor = RemoteProfileFrames.access$parseManifest(remoteProfileFrames, str, StringsKt.decodeToString(raw));
                    int bytes4 = descriptor.getBytes();
                    this.L$0$5f790d9c = $this$withLock_u24default$iv;
                    this.L$1$5f790d9c = remoteProfileFrames;
                    this.L$2 = str;
                    this.L$3$5f790d9c = image;
                    this.L$4$5f790d9c = metadata;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(previous);
                    this.L$6 = raw;
                    this.L$7$5f790d9c = descriptor;
                    this.label = 3;
                    objFetch = remoteProfileFrames.fetch("https://apiv2.kawaiianimes.app/profile-frames/v1/" + str + "/frame.webp", bytes4, this);
                    if (objFetch == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bytes = (byte[]) objFetch;
                    if (bytes.length == descriptor.getBytes()) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalStateException("Check failed.");
                    }
                    remoteProfileFrames.files.createDirectories(remoteProfileFrames.folder);
                    RemoteProfileFrames.access$store(remoteProfileFrames, image, bytes);
                    RemoteProfileFrames.access$store(remoteProfileFrames, metadata, raw);
                    BaseLogger baseLogger3 = remoteProfileFrames.log;
                    baseLogger3.getTag();
                    this_$iv$iv = baseLogger3;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                        String str5 = "Remote frame downloaded: " + str + ", " + bytes.length + " bytes";
                    }
                    remoteFrameManifest = descriptor;
                    RemoteFrameManifest manifest5 = remoteFrameManifest;
                    Path path5 = image;
                    Iterable $this$filter$iv5 = CollectionsKt.take(manifest5.getEffects(), 12);
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        if (((RemoteFrameEffect) element$iv$iv).isSupported()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    LocalProfileFrame it5 = new LocalProfileFrame(path5, (List) destination$iv$iv);
                    remoteProfileFrames.available.setValue(MapsKt.plus((Map) remoteProfileFrames.available.getValue(), TuplesKt.to(str, it5)));
                    localProfileFrame = it5;
                    LocalProfileFrame localProfileFrame4 = localProfileFrame;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return localProfileFrame4;
                case 3:
                    descriptor = this.L$7$5f790d9c;
                    raw = (byte[]) this.L$6;
                    metadata = this.L$4$5f790d9c;
                    image = this.L$3$5f790d9c;
                    str = (String) this.L$2;
                    remoteProfileFrames = this.L$1$5f790d9c;
                    $this$withLock_u24default$iv = this.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objFetch = $result;
                    bytes = (byte[]) objFetch;
                    if (bytes.length == descriptor.getBytes()) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalStateException("Check failed.");
                    }
                    remoteProfileFrames.files.createDirectories(remoteProfileFrames.folder);
                    RemoteProfileFrames.access$store(remoteProfileFrames, image, bytes);
                    RemoteProfileFrames.access$store(remoteProfileFrames, metadata, raw);
                    BaseLogger baseLogger4 = remoteProfileFrames.log;
                    baseLogger4.getTag();
                    this_$iv$iv = baseLogger4;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                        String str6 = "Remote frame downloaded: " + str + ", " + bytes.length + " bytes";
                    }
                    remoteFrameManifest = descriptor;
                    RemoteFrameManifest manifest6 = remoteFrameManifest;
                    Path path6 = image;
                    Iterable $this$filter$iv6 = CollectionsKt.take(manifest6.getEffects(), 12);
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        if (((RemoteFrameEffect) element$iv$iv).isSupported()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    LocalProfileFrame it6 = new LocalProfileFrame(path6, (List) destination$iv$iv);
                    remoteProfileFrames.available.setValue(MapsKt.plus((Map) remoteProfileFrames.available.getValue(), TuplesKt.to(str, it6)));
                    localProfileFrame = it6;
                    LocalProfileFrame localProfileFrame5 = localProfileFrame;
                    $this$withLock_u24default$iv.unlock((Object) null);
                    return localProfileFrame5;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th6) {
            $this$withLock_u24default$iv.unlock((Object) null);
            throw th6;
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
