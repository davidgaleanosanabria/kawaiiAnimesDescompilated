package com.darkdeveloper.kawaiianimes.ui.player.platform;

import io.ktor.server.routing.RoutingContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopHlsProxy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$start$2$1$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"})
@DebugMetadata(f = "DesktopHlsProxy.kt", l = {916, 934, 952, 970, 338, 988, 1018, 1034, 1064, 1106, 412}, nl = {930, 948, 966, 984, 339, 1002, 1032, 1048, 1078, 1120, 416}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "Z$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "Z$0", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "I$1", "I$2", "I$3", "J$0"}, n = {"$this$get", "session", "requestedSource", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "$this$get", "session", "requestedSource", "targetUrl", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "$this$get", "session", "requestedSource", "targetUrl", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "$this$get", "session", "requestedSource", "targetUrl", "cacheKey", "resourceKind", "attempt", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "encryptedWithAes128", "maxAttempts", "success", "$this$get", "session", "requestedSource", "targetUrl", "cacheKey", "resourceKind", "attempt", "encryptedWithAes128", "maxAttempts", "success", "sendingToPlayer", "$this$get", "session", "requestedSource", "targetUrl", "cacheKey", "resourceKind", "attempt", "response", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "encryptedWithAes128", "maxAttempts", "success", "sendingToPlayer", "$this$get", "session", "requestedSource", "targetUrl", "cacheKey", "resourceKind", "attempt", "response", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "encryptedWithAes128", "maxAttempts", "success", "sendingToPlayer", "$this$get", "session", "requestedSource", "targetUrl", "cacheKey", "resourceKind", "attempt", "response", "bytes", "$this$respond$iv", "message$iv", "encryptedWithAes128", "maxAttempts", "success", "sendingToPlayer", "$this$get", "session", "requestedSource", "targetUrl", "cacheKey", "resourceKind", "attempt", "e", "msg", "offlineMessage", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "encryptedWithAes128", "maxAttempts", "success", "sendingToPlayer", "isBrokenPipe", "$this$get", "session", "requestedSource", "targetUrl", "cacheKey", "resourceKind", "attempt", "e", "msg", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "encryptedWithAes128", "maxAttempts", "success", "sendingToPlayer", "isBrokenPipe", "$this$get", "session", "requestedSource", "targetUrl", "cacheKey", "resourceKind", "attempt", "e", "msg", "encryptedWithAes128", "maxAttempts", "success", "sendingToPlayer", "isBrokenPipe", "retryDelayMs"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$start$2$1$2", v = 2)
@SourceDebugExtension({"SMAP\nDesktopHlsProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$start$2$1$2\n+ 2 ApplicationResponseFunctions.kt\nio/ktor/server/response/ApplicationResponseFunctionsKt\n+ 3 Type.kt\nio/ktor/util/reflect/TypeKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 6 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,913:1\n48#2,2:914\n25#2:916\n26#2:930\n50#2:931\n48#2,2:932\n25#2:934\n26#2:948\n50#2:949\n48#2,2:950\n25#2:952\n26#2:966\n50#2:967\n48#2,2:968\n25#2:970\n26#2:984\n50#2:985\n48#2,2:986\n25#2:988\n26#2:1002\n50#2:1003\n48#2,2:1016\n25#2:1018\n26#2:1032\n50#2:1033\n25#2:1034\n26#2:1048\n48#2,2:1062\n25#2:1064\n26#2:1078\n50#2:1079\n48#2,2:1104\n25#2:1106\n26#2:1120\n50#2:1121\n97#3,4:917\n119#3,8:921\n101#3:929\n97#3,4:935\n119#3,8:939\n101#3:947\n97#3,4:953\n119#3,8:957\n101#3:965\n97#3,4:971\n119#3,8:975\n101#3:983\n97#3,4:989\n119#3,8:993\n101#3:1001\n97#3,4:1019\n119#3,8:1023\n101#3:1031\n97#3,4:1035\n119#3,8:1039\n101#3:1047\n97#3,4:1065\n119#3,8:1069\n101#3:1077\n97#3,4:1107\n119#3,8:1111\n101#3:1119\n133#4,2:1004\n135#4:1015\n133#4,2:1050\n135#4:1061\n133#4,2:1080\n135#4:1091\n164#4,2:1092\n166#4:1103\n31#5,9:1006\n31#5,9:1052\n31#5,9:1082\n31#5,9:1094\n1307#6:1049\n*S KotlinDebug\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$start$2$1$2\n*L\n303#1:914,2\n303#1:916\n303#1:930\n303#1:931\n309#1:932,2\n309#1:934\n309#1:948\n309#1:949\n315#1:950,2\n315#1:952\n315#1:966\n315#1:967\n333#1:968,2\n333#1:970\n333#1:984\n333#1:985\n340#1:986,2\n340#1:988\n340#1:1002\n340#1:1003\n348#1:1016,2\n348#1:1018\n348#1:1032\n348#1:1033\n357#1:1034\n357#1:1048\n395#1:1062,2\n395#1:1064\n395#1:1078\n395#1:1079\n407#1:1104,2\n407#1:1106\n407#1:1120\n407#1:1121\n303#1:917,4\n303#1:921,8\n303#1:929\n309#1:935,4\n309#1:939,8\n309#1:947\n315#1:953,4\n315#1:957,8\n315#1:965\n333#1:971,4\n333#1:975,8\n333#1:983\n340#1:989,4\n340#1:993,8\n340#1:1001\n348#1:1019,4\n348#1:1023,8\n348#1:1031\n357#1:1035,4\n357#1:1039,8\n357#1:1047\n395#1:1065,4\n395#1:1069,8\n395#1:1077\n407#1:1107,4\n407#1:1111,8\n407#1:1119\n345#1:1004,2\n345#1:1015\n389#1:1050,2\n389#1:1061\n402#1:1080,2\n402#1:1091\n405#1:1092,2\n405#1:1103\n345#1:1006,9\n389#1:1052,9\n402#1:1082,9\n405#1:1094,9\n364#1:1049\n*E\n"})
final class DesktopHlsProxy$start$2$1$2 extends SuspendLambda implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
    private Object L$1;
    private Object L$2;
    private Object L$3;
    private Object L$4;
    private Object L$5;
    private Object L$6;
    private Object L$7;
    private Object L$8;
    private Object L$9;
    private Object L$10;
    private Object L$11;
    private Object L$12;
    private Object L$13;
    private Object L$14;
    private boolean Z$0;
    private int I$0;
    private int I$1;
    private int I$2;
    private int I$3;
    private long J$0;
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ DesktopHlsProxy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopHlsProxy$start$2$1$2(DesktopHlsProxy $receiver, Continuation<? super DesktopHlsProxy$start$2$1$2> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> desktopHlsProxy$start$2$1$2 = new DesktopHlsProxy$start$2$1$2(this.this$0, continuation);
        desktopHlsProxy$start$2$1$2.L$0 = value;
        return desktopHlsProxy$start$2$1$2;
    }

    private Object invoke(RoutingContext p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0996  */
    /* JADX WARN: Code duplicated, block: B:110:0x0a1e A[Catch: Exception -> 0x0b7c, TryCatch #1 {Exception -> 0x0b7c, blocks: (B:68:0x05ce, B:72:0x05e1, B:79:0x06ad, B:81:0x06bc, B:82:0x06f6, B:84:0x0704, B:90:0x0834, B:92:0x0838, B:94:0x0848, B:96:0x0877, B:97:0x0883, B:99:0x0893, B:100:0x08dc, B:102:0x08ea, B:108:0x0a1a, B:110:0x0a1e, B:111:0x0a2e, B:112:0x0a2f, B:113:0x0a5b, B:115:0x0a69, B:78:0x06a8, B:89:0x0830, B:107:0x0a16, B:120:0x0b72), top: B:194:0x0011, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0a2f A[Catch: Exception -> 0x0b7c, TryCatch #1 {Exception -> 0x0b7c, blocks: (B:68:0x05ce, B:72:0x05e1, B:79:0x06ad, B:81:0x06bc, B:82:0x06f6, B:84:0x0704, B:90:0x0834, B:92:0x0838, B:94:0x0848, B:96:0x0877, B:97:0x0883, B:99:0x0893, B:100:0x08dc, B:102:0x08ea, B:108:0x0a1a, B:110:0x0a1e, B:111:0x0a2e, B:112:0x0a2f, B:113:0x0a5b, B:115:0x0a69, B:78:0x06a8, B:89:0x0830, B:107:0x0a16, B:120:0x0b72), top: B:194:0x0011, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0b02  */
    /* JADX WARN: Code duplicated, block: B:121:0x0b76  */
    /* JADX WARN: Code duplicated, block: B:54:0x044c  */
    /* JADX WARN: Code duplicated, block: B:58:0x045c  */
    /* JADX WARN: Code duplicated, block: B:63:0x055a  */
    /* JADX WARN: Code duplicated, block: B:67:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:75:0x0658  */
    /* JADX WARN: Code duplicated, block: B:92:0x0838 A[Catch: Exception -> 0x0b7c, TryCatch #1 {Exception -> 0x0b7c, blocks: (B:68:0x05ce, B:72:0x05e1, B:79:0x06ad, B:81:0x06bc, B:82:0x06f6, B:84:0x0704, B:90:0x0834, B:92:0x0838, B:94:0x0848, B:96:0x0877, B:97:0x0883, B:99:0x0893, B:100:0x08dc, B:102:0x08ea, B:108:0x0a1a, B:110:0x0a1e, B:111:0x0a2e, B:112:0x0a2f, B:113:0x0a5b, B:115:0x0a69, B:78:0x06a8, B:89:0x0830, B:107:0x0a16, B:120:0x0b72), top: B:194:0x0011, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0848 A[Catch: Exception -> 0x0b7c, TryCatch #1 {Exception -> 0x0b7c, blocks: (B:68:0x05ce, B:72:0x05e1, B:79:0x06ad, B:81:0x06bc, B:82:0x06f6, B:84:0x0704, B:90:0x0834, B:92:0x0838, B:94:0x0848, B:96:0x0877, B:97:0x0883, B:99:0x0893, B:100:0x08dc, B:102:0x08ea, B:108:0x0a1a, B:110:0x0a1e, B:111:0x0a2e, B:112:0x0a2f, B:113:0x0a5b, B:115:0x0a69, B:78:0x06a8, B:89:0x0830, B:107:0x0a16, B:120:0x0b72), top: B:194:0x0011, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0877 A[Catch: Exception -> 0x0b7c, TryCatch #1 {Exception -> 0x0b7c, blocks: (B:68:0x05ce, B:72:0x05e1, B:79:0x06ad, B:81:0x06bc, B:82:0x06f6, B:84:0x0704, B:90:0x0834, B:92:0x0838, B:94:0x0848, B:96:0x0877, B:97:0x0883, B:99:0x0893, B:100:0x08dc, B:102:0x08ea, B:108:0x0a1a, B:110:0x0a1e, B:111:0x0a2e, B:112:0x0a2f, B:113:0x0a5b, B:115:0x0a69, B:78:0x06a8, B:89:0x0830, B:107:0x0a16, B:120:0x0b72), top: B:194:0x0011, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0893 A[Catch: Exception -> 0x0b7c, TryCatch #1 {Exception -> 0x0b7c, blocks: (B:68:0x05ce, B:72:0x05e1, B:79:0x06ad, B:81:0x06bc, B:82:0x06f6, B:84:0x0704, B:90:0x0834, B:92:0x0838, B:94:0x0848, B:96:0x0877, B:97:0x0883, B:99:0x0893, B:100:0x08dc, B:102:0x08ea, B:108:0x0a1a, B:110:0x0a1e, B:111:0x0a2e, B:112:0x0a2f, B:113:0x0a5b, B:115:0x0a69, B:78:0x06a8, B:89:0x0830, B:107:0x0a16, B:120:0x0b72), top: B:194:0x0011, outer: #5 }] */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0c62: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('session' com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$SourceSession)])
, block:B:149:0x0c5c */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0ead: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('session' com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$SourceSession)])
, block:B:169:0x0ea0 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x107b: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('session' com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$SourceSession)])
, block:B:182:0x104d */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0ce3: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('requestedSource' java.lang.String)]), block:B:153:0x0cae */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0f28: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('requestedSource' java.lang.String)]), block:B:173:0x0ef9 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x1080: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('requestedSource' java.lang.String)]), block:B:182:0x104d */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0cec: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('targetUrl' java.lang.String)]), block:B:153:0x0cae */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0f31: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('targetUrl' java.lang.String)]), block:B:173:0x0ef9 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x1089: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('targetUrl' java.lang.String)]), block:B:182:0x104d */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0c1c: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('cacheKey' java.lang.String)]) (LINE:388), block:B:146:0x0c1c */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0e4a: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('cacheKey' java.lang.String)]) (LINE:402), block:B:163:0x0e4a */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0e96: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('cacheKey' java.lang.String)]) (LINE:405), block:B:168:0x0e96 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0ea4: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('cacheKey' java.lang.String)]), block:B:169:0x0ea0 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x108f: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('cacheKey' java.lang.String)]), block:B:182:0x104d */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0cfe: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r16 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('resourceKind' com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind)])
, block:B:153:0x0cae */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0f3d: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r16 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('resourceKind' com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind)])
, block:B:173:0x0ef9 */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x1095: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r16 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('resourceKind' com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind)])
, block:B:182:0x104d */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0d57: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('encryptedWithAes128' boolean)]), block:B:153:0x0cae */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0f87: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('encryptedWithAes128' boolean)]), block:B:173:0x0ef9 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x10cb: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('encryptedWithAes128' boolean)]), block:B:182:0x104d */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0d5d: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('maxAttempts' int)]), block:B:153:0x0cae */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0e51: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('maxAttempts' int)]), block:B:163:0x0e4a */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0e62: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r18 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('maxAttempts' int)]), block:B:164:0x0e5d */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0d07: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('attempt' kotlin.jvm.internal.Ref$IntRef)]), block:B:153:0x0cae */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0e4c: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('attempt' kotlin.jvm.internal.Ref$IntRef)]), block:B:163:0x0e4a */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0e5d: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r19 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('attempt' kotlin.jvm.internal.Ref$IntRef)]) (LINE:403), block:B:164:0x0e5d */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0d63: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('success' boolean)]), block:B:153:0x0cae */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x0f93: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('success' boolean)]), block:B:173:0x0ef9 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x10d7: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('success' boolean)]), block:B:182:0x104d */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x0c03: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r21 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('sendingToPlayer' boolean)]), block:B:140:0x0c03 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x0d69: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r21 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('sendingToPlayer' boolean)]), block:B:153:0x0cae */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x0f99: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r21 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('sendingToPlayer' boolean)]), block:B:173:0x0ef9 */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x10dd: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r21 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('sendingToPlayer' boolean)]), block:B:182:0x104d */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 4474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$start$2$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((RoutingContext) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
