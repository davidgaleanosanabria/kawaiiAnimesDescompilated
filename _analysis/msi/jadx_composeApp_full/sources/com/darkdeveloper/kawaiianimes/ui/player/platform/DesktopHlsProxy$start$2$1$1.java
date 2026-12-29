package com.darkdeveloper.kawaiianimes.ui.player.platform;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind;
import io.ktor.http.ContentType;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.routing.RoutingContext;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: DesktopHlsProxy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$start$2$1$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"})
@DebugMetadata(f = "DesktopHlsProxy.kt", l = {916, 934, 255, 952, 982, 998, 1028, 1046}, nl = {930, 948, 256, 966, 996, 1012, 1042, 1060}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"}, n = {"$this$get", "session", "requestedSource", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "$this$get", "session", "requestedSource", "targetUrl", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "$this$get", "session", "requestedSource", "targetUrl", "$this$get", "session", "requestedSource", "targetUrl", "response", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "$this$get", "session", "requestedSource", "targetUrl", "response", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "$this$get", "session", "requestedSource", "targetUrl", "response", "content", "baseUrl", "queryParams", "rewritten", "$this$respond$iv", "message$iv", "$this$get", "session", "requestedSource", "targetUrl", "e", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "$this$get", "session", "requestedSource", "targetUrl", "e", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$start$2$1$1", v = 2)
@SourceDebugExtension({"SMAP\nDesktopHlsProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$start$2$1$1\n+ 2 ApplicationResponseFunctions.kt\nio/ktor/server/response/ApplicationResponseFunctionsKt\n+ 3 Type.kt\nio/ktor/util/reflect/TypeKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 6 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,913:1\n48#2,2:914\n25#2:916\n26#2:930\n50#2:931\n48#2,2:932\n25#2:934\n26#2:948\n50#2:949\n48#2,2:950\n25#2:952\n26#2:966\n50#2:967\n48#2,2:980\n25#2:982\n26#2:996\n50#2:997\n25#2:998\n26#2:1012\n48#2,2:1026\n25#2:1028\n26#2:1042\n50#2:1043\n48#2,2:1044\n25#2:1046\n26#2:1060\n50#2:1061\n97#3,4:917\n119#3,8:921\n101#3:929\n97#3,4:935\n119#3,8:939\n101#3:947\n97#3,4:953\n119#3,8:957\n101#3:965\n97#3,4:983\n119#3,8:987\n101#3:995\n97#3,4:999\n119#3,8:1003\n101#3:1011\n97#3,4:1029\n119#3,8:1033\n101#3:1041\n97#3,4:1047\n119#3,8:1051\n101#3:1059\n133#4,2:968\n135#4:979\n164#4,2:1014\n166#4:1025\n31#5,9:970\n31#5,9:1016\n1307#6:1013\n*S KotlinDebug\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$start$2$1$1\n*L\n244#1:914,2\n244#1:916\n244#1:930\n244#1:931\n250#1:932,2\n250#1:934\n250#1:948\n250#1:949\n257#1:950,2\n257#1:952\n257#1:966\n257#1:967\n266#1:980,2\n266#1:982\n266#1:996\n266#1:997\n282#1:998\n282#1:1012\n291#1:1026,2\n291#1:1028\n291#1:1042\n291#1:1043\n294#1:1044,2\n294#1:1046\n294#1:1060\n294#1:1061\n244#1:917,4\n244#1:921,8\n244#1:929\n250#1:935,4\n250#1:939,8\n250#1:947\n257#1:953,4\n257#1:957,8\n257#1:965\n266#1:983,4\n266#1:987,8\n266#1:995\n282#1:999,4\n282#1:1003,8\n282#1:1011\n291#1:1029,4\n291#1:1033,8\n291#1:1041\n294#1:1047,4\n294#1:1051,8\n294#1:1059\n262#1:968,2\n262#1:979\n288#1:1014,2\n288#1:1025\n262#1:970,9\n288#1:1016,9\n287#1:1013\n*E\n"})
final class DesktopHlsProxy$start$2$1$1 extends SuspendLambda implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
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
    private int label;
    private /* synthetic */ Object L$0;
    private /* synthetic */ DesktopHlsProxy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopHlsProxy$start$2$1$1(DesktopHlsProxy $receiver, Continuation<? super DesktopHlsProxy$start$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> desktopHlsProxy$start$2$1$1 = new DesktopHlsProxy$start$2$1$1(this.this$0, continuation);
        desktopHlsProxy$start$2$1$1.L$0 = value;
        return desktopHlsProxy$start$2$1$1;
    }

    private Object invoke(RoutingContext p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x031e A[Catch: Exception -> 0x074d, TryCatch #1 {Exception -> 0x074d, blocks: (B:35:0x02b5, B:42:0x030f, B:44:0x031e, B:45:0x0358, B:47:0x0366, B:53:0x0438, B:55:0x043c, B:57:0x044c, B:59:0x047b, B:60:0x0487, B:62:0x0497, B:63:0x04a1, B:64:0x04e0, B:66:0x04ee, B:72:0x05c0, B:74:0x05c4, B:76:0x0608, B:78:0x061c, B:79:0x0658, B:81:0x0666, B:41:0x030a, B:52:0x0434, B:71:0x05bc, B:86:0x0746), top: B:118:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:55:0x043c A[Catch: Exception -> 0x074d, TryCatch #1 {Exception -> 0x074d, blocks: (B:35:0x02b5, B:42:0x030f, B:44:0x031e, B:45:0x0358, B:47:0x0366, B:53:0x0438, B:55:0x043c, B:57:0x044c, B:59:0x047b, B:60:0x0487, B:62:0x0497, B:63:0x04a1, B:64:0x04e0, B:66:0x04ee, B:72:0x05c0, B:74:0x05c4, B:76:0x0608, B:78:0x061c, B:79:0x0658, B:81:0x0666, B:41:0x030a, B:52:0x0434, B:71:0x05bc, B:86:0x0746), top: B:118:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x044c A[Catch: Exception -> 0x074d, TryCatch #1 {Exception -> 0x074d, blocks: (B:35:0x02b5, B:42:0x030f, B:44:0x031e, B:45:0x0358, B:47:0x0366, B:53:0x0438, B:55:0x043c, B:57:0x044c, B:59:0x047b, B:60:0x0487, B:62:0x0497, B:63:0x04a1, B:64:0x04e0, B:66:0x04ee, B:72:0x05c0, B:74:0x05c4, B:76:0x0608, B:78:0x061c, B:79:0x0658, B:81:0x0666, B:41:0x030a, B:52:0x0434, B:71:0x05bc, B:86:0x0746), top: B:118:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x047b A[Catch: Exception -> 0x074d, TryCatch #1 {Exception -> 0x074d, blocks: (B:35:0x02b5, B:42:0x030f, B:44:0x031e, B:45:0x0358, B:47:0x0366, B:53:0x0438, B:55:0x043c, B:57:0x044c, B:59:0x047b, B:60:0x0487, B:62:0x0497, B:63:0x04a1, B:64:0x04e0, B:66:0x04ee, B:72:0x05c0, B:74:0x05c4, B:76:0x0608, B:78:0x061c, B:79:0x0658, B:81:0x0666, B:41:0x030a, B:52:0x0434, B:71:0x05bc, B:86:0x0746), top: B:118:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0497 A[Catch: Exception -> 0x074d, TryCatch #1 {Exception -> 0x074d, blocks: (B:35:0x02b5, B:42:0x030f, B:44:0x031e, B:45:0x0358, B:47:0x0366, B:53:0x0438, B:55:0x043c, B:57:0x044c, B:59:0x047b, B:60:0x0487, B:62:0x0497, B:63:0x04a1, B:64:0x04e0, B:66:0x04ee, B:72:0x05c0, B:74:0x05c4, B:76:0x0608, B:78:0x061c, B:79:0x0658, B:81:0x0666, B:41:0x030a, B:52:0x0434, B:71:0x05bc, B:86:0x0746), top: B:118:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x056f  */
    /* JADX WARN: Code duplicated, block: B:74:0x05c4 A[Catch: Exception -> 0x074d, TryCatch #1 {Exception -> 0x074d, blocks: (B:35:0x02b5, B:42:0x030f, B:44:0x031e, B:45:0x0358, B:47:0x0366, B:53:0x0438, B:55:0x043c, B:57:0x044c, B:59:0x047b, B:60:0x0487, B:62:0x0497, B:63:0x04a1, B:64:0x04e0, B:66:0x04ee, B:72:0x05c0, B:74:0x05c4, B:76:0x0608, B:78:0x061c, B:79:0x0658, B:81:0x0666, B:41:0x030a, B:52:0x0434, B:71:0x05bc, B:86:0x0746), top: B:118:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0608 A[Catch: Exception -> 0x074d, TryCatch #1 {Exception -> 0x074d, blocks: (B:35:0x02b5, B:42:0x030f, B:44:0x031e, B:45:0x0358, B:47:0x0366, B:53:0x0438, B:55:0x043c, B:57:0x044c, B:59:0x047b, B:60:0x0487, B:62:0x0497, B:63:0x04a1, B:64:0x04e0, B:66:0x04ee, B:72:0x05c0, B:74:0x05c4, B:76:0x0608, B:78:0x061c, B:79:0x0658, B:81:0x0666, B:41:0x030a, B:52:0x0434, B:71:0x05bc, B:86:0x0746), top: B:118:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x061a  */
    /* JADX WARN: Code duplicated, block: B:83:0x06f1  */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x07a8: MOVE (r2 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('session' com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$SourceSession)])
, block:B:94:0x07a2 */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0953: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('session' com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$SourceSession)])
, block:B:107:0x0926 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0829: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('requestedSource' java.lang.String)]), block:B:97:0x07f4 */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x095b: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r14 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('requestedSource' java.lang.String)]), block:B:107:0x0926 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x078c: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('targetUrl' java.lang.String)]) (LINE:288), block:B:91:0x078c */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0832: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('targetUrl' java.lang.String)]), block:B:97:0x07f4 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0964: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('targetUrl' java.lang.String)]), block:B:107:0x0926 */
    public final Object invokeSuspend(Object $result) {
        KType kTypeTypeOf;
        DesktopHlsProxy.SourceSession session;
        String requestedSource;
        String targetUrl;
        DesktopHlsProxy.SourceSession session2;
        KType kTypeTypeOf2;
        String requestedSource2;
        String targetUrl2;
        String targetUrl3;
        String targetUrl4;
        String requestedSource3;
        DesktopHlsProxy.SourceSession session3;
        Object objLoadResource;
        DesktopHlsProxy.UpstreamBody response;
        String str;
        ApplicationCall $this$respond$iv;
        Object message$iv;
        KClass orCreateKotlinClass;
        KType kTypeTypeOf3;
        BaseLogger this_$iv$iv;
        ApplicationCall $this$respond$iv2;
        Object message$iv2;
        KClass orCreateKotlinClass2;
        KType kTypeTypeOf4;
        ApplicationCall $this$respond$iv3;
        KClass orCreateKotlinClass3;
        KType kTypeTypeOf5;
        KType kTypeTypeOf6;
        KType kTypeTypeOf7;
        RoutingContext $this$get = (RoutingContext) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    session3 = this.this$0.source;
                    String str2 = $this$get.getCall().getRequest().getQueryParameters().get("source");
                    requestedSource3 = str2;
                    if (str2 != null && !Intrinsics.areEqual(requestedSource3, String.valueOf(session3.getId()))) {
                        ApplicationCall $this$respond$iv4 = $this$get.getCall();
                        HttpStatusCode status$iv = HttpStatusCode.Companion.getGone();
                        $this$respond$iv4.getResponse().status(status$iv);
                        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
                        try {
                            kTypeTypeOf7 = Reflection.typeOf(String.class);
                            break;
                        } catch (Throwable unused) {
                            kTypeTypeOf7 = null;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$get);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(session3);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(requestedSource3);
                        this.L$3 = SpillingKt.nullOutSpilledVariable($this$respond$iv4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(status$iv);
                        this.L$5 = SpillingKt.nullOutSpilledVariable("Obsolete playback source");
                        this.L$6 = SpillingKt.nullOutSpilledVariable($this$respond$iv4);
                        this.L$7 = SpillingKt.nullOutSpilledVariable("Obsolete playback source");
                        this.label = 1;
                        if ($this$respond$iv4.respond("Obsolete playback source", new TypeInfo(orCreateKotlinClass4, false, kTypeTypeOf7), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    String str3 = $this$get.getCall().getRequest().getQueryParameters().get("url");
                    targetUrl4 = str3;
                    String str4 = str3;
                    if (str4 == null || str4.length() == 0) {
                        ApplicationCall $this$respond$iv5 = $this$get.getCall();
                        HttpStatusCode status$iv2 = HttpStatusCode.Companion.getBadRequest();
                        $this$respond$iv5.getResponse().status(status$iv2);
                        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
                        try {
                            kTypeTypeOf6 = Reflection.typeOf(String.class);
                            break;
                        } catch (Throwable unused2) {
                            kTypeTypeOf6 = null;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$get);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(session3);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(requestedSource3);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(targetUrl4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable($this$respond$iv5);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(status$iv2);
                        this.L$6 = SpillingKt.nullOutSpilledVariable("Missing url param");
                        this.L$7 = SpillingKt.nullOutSpilledVariable($this$respond$iv5);
                        this.L$8 = SpillingKt.nullOutSpilledVariable("Missing url param");
                        this.label = 2;
                        if ($this$respond$iv5.respond("Missing url param", new TypeInfo(orCreateKotlinClass5, false, kTypeTypeOf6), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    this.L$0 = $this$get;
                    this.L$1 = session3;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(requestedSource3);
                    this.L$3 = targetUrl4;
                    this.label = 3;
                    objLoadResource = this.this$0.loadResource(targetUrl4, StreamingResourceKind.QUALITY_PLAYLIST, session3, false, (Continuation) this);
                    if (objLoadResource == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    response = (DesktopHlsProxy.UpstreamBody) objLoadResource;
                    if (this.this$0.source != session3) {
                        $this$respond$iv3 = $this$get.getCall();
                        HttpStatusCode status$iv3 = HttpStatusCode.Companion.getGone();
                        $this$respond$iv3.getResponse().status(status$iv3);
                        orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                        try {
                            kTypeTypeOf5 = Reflection.typeOf(String.class);
                            break;
                        } catch (Throwable unused3) {
                            kTypeTypeOf5 = null;
                        }
                        this.L$0 = $this$get;
                        this.L$1 = session3;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(requestedSource3);
                        this.L$3 = targetUrl4;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(response);
                        this.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv3);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(status$iv3);
                        this.L$7 = SpillingKt.nullOutSpilledVariable("Obsolete playback source");
                        this.L$8 = SpillingKt.nullOutSpilledVariable($this$respond$iv3);
                        this.L$9 = SpillingKt.nullOutSpilledVariable("Obsolete playback source");
                        this.label = 4;
                        if ($this$respond$iv3.respond("Obsolete playback source", new TypeInfo(orCreateKotlinClass3, false, kTypeTypeOf5), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    if (!Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getOK())) {
                        String content = new String(response.getBytes(), Charsets.UTF_8);
                        String baseUrl = StringsKt.substringBeforeLast$default(StringsKt.substringBefore$default(targetUrl4, "?", (String) null, 2, (Object) null), "/", (String) null, 2, (Object) null) + "/";
                        if (StringsKt.contains$default(targetUrl4, "?", false, 2, (Object) null)) {
                            str = "?" + StringsKt.substringAfter$default(targetUrl4, "?", (String) null, 2, (Object) null);
                        } else {
                            str = "";
                        }
                        String queryParams = str;
                        final String rewritten = this.this$0.rewriteM3u8(content, baseUrl, queryParams, response.getFromCache(), session3.getId());
                        $this$respond$iv = $this$get.getCall();
                        message$iv = new OutgoingContent.ByteArrayContent() { // from class: com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$start$2$1$1.2
                            private final ContentType contentType = ContentType.Companion.parse("application/vnd.apple.mpegurl");

                            public final ContentType getContentType() {
                                return this.contentType;
                            }

                            public final byte[] bytes() {
                                byte[] bytes = rewritten.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                return bytes;
                            }
                        };
                        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(AnonymousClass2.class);
                        try {
                            kTypeTypeOf3 = Reflection.typeOf(AnonymousClass2.class);
                            break;
                        } catch (Throwable unused4) {
                            kTypeTypeOf3 = null;
                        }
                        this.L$0 = $this$get;
                        this.L$1 = session3;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(requestedSource3);
                        this.L$3 = targetUrl4;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(response);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(content);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(baseUrl);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(queryParams);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(rewritten);
                        this.L$9 = SpillingKt.nullOutSpilledVariable($this$respond$iv);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(message$iv);
                        this.label = 6;
                        if ($this$respond$iv.respond(message$iv, new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf3), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    BaseLogger baseLogger = this.this$0.log;
                    baseLogger.getTag();
                    this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                        String str5 = "Upstream m3u8 error: " + response.getStatus() + " for " + targetUrl4;
                    }
                    if (Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getBadGateway())) {
                        DesktopHlsProxy.access$markServerDead(this.this$0, "HTTP 502 en manifiesto HLS", session3);
                    }
                    $this$respond$iv2 = $this$get.getCall();
                    HttpStatusCode status$iv4 = response.getStatus();
                    message$iv2 = "Upstream error: " + response.getStatus();
                    $this$respond$iv2.getResponse().status(status$iv4);
                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                    try {
                        kTypeTypeOf4 = Reflection.typeOf(String.class);
                        break;
                    } catch (Throwable unused5) {
                        kTypeTypeOf4 = null;
                    }
                    this.L$0 = $this$get;
                    this.L$1 = session3;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(requestedSource3);
                    this.L$3 = targetUrl4;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(response);
                    this.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv2);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(status$iv4);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(message$iv2);
                    this.L$8 = SpillingKt.nullOutSpilledVariable($this$respond$iv2);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(message$iv2);
                    this.label = 5;
                    if ($this$respond$iv2.respond(message$iv2, new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf4), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 3:
                    targetUrl4 = (String) this.L$3;
                    requestedSource3 = (String) this.L$2;
                    session3 = (DesktopHlsProxy.SourceSession) this.L$1;
                    ResultKt.throwOnFailure($result);
                    objLoadResource = $result;
                    response = (DesktopHlsProxy.UpstreamBody) objLoadResource;
                    if (this.this$0.source != session3) {
                        $this$respond$iv3 = $this$get.getCall();
                        HttpStatusCode status$iv5 = HttpStatusCode.Companion.getGone();
                        $this$respond$iv3.getResponse().status(status$iv5);
                        orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                        kTypeTypeOf5 = Reflection.typeOf(String.class);
                        this.L$0 = $this$get;
                        this.L$1 = session3;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(requestedSource3);
                        this.L$3 = targetUrl4;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(response);
                        this.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv3);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(status$iv5);
                        this.L$7 = SpillingKt.nullOutSpilledVariable("Obsolete playback source");
                        this.L$8 = SpillingKt.nullOutSpilledVariable($this$respond$iv3);
                        this.L$9 = SpillingKt.nullOutSpilledVariable("Obsolete playback source");
                        this.label = 4;
                        if ($this$respond$iv3.respond("Obsolete playback source", new TypeInfo(orCreateKotlinClass3, false, kTypeTypeOf5), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    if (!Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getOK())) {
                        String content2 = new String(response.getBytes(), Charsets.UTF_8);
                        String baseUrl2 = StringsKt.substringBeforeLast$default(StringsKt.substringBefore$default(targetUrl4, "?", (String) null, 2, (Object) null), "/", (String) null, 2, (Object) null) + "/";
                        if (StringsKt.contains$default(targetUrl4, "?", false, 2, (Object) null)) {
                            str = "?" + StringsKt.substringAfter$default(targetUrl4, "?", (String) null, 2, (Object) null);
                        } else {
                            str = "";
                        }
                        String queryParams2 = str;
                        final String rewritten2 = this.this$0.rewriteM3u8(content2, baseUrl2, queryParams2, response.getFromCache(), session3.getId());
                        $this$respond$iv = $this$get.getCall();
                        message$iv = new OutgoingContent.ByteArrayContent() { // from class: com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$start$2$1$1.2
                            private final ContentType contentType = ContentType.Companion.parse("application/vnd.apple.mpegurl");

                            public final ContentType getContentType() {
                                return this.contentType;
                            }

                            public final byte[] bytes() {
                                byte[] bytes = rewritten2.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                return bytes;
                            }
                        };
                        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(AnonymousClass2.class);
                        kTypeTypeOf3 = Reflection.typeOf(AnonymousClass2.class);
                        this.L$0 = $this$get;
                        this.L$1 = session3;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(requestedSource3);
                        this.L$3 = targetUrl4;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(response);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(content2);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(baseUrl2);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(queryParams2);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(rewritten2);
                        this.L$9 = SpillingKt.nullOutSpilledVariable($this$respond$iv);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(message$iv);
                        this.label = 6;
                        if ($this$respond$iv.respond(message$iv, new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf3), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    BaseLogger baseLogger2 = this.this$0.log;
                    baseLogger2.getTag();
                    this_$iv$iv = baseLogger2;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                        String str6 = "Upstream m3u8 error: " + response.getStatus() + " for " + targetUrl4;
                    }
                    if (Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getBadGateway())) {
                        DesktopHlsProxy.access$markServerDead(this.this$0, "HTTP 502 en manifiesto HLS", session3);
                    }
                    $this$respond$iv2 = $this$get.getCall();
                    HttpStatusCode status$iv6 = response.getStatus();
                    message$iv2 = "Upstream error: " + response.getStatus();
                    $this$respond$iv2.getResponse().status(status$iv6);
                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                    kTypeTypeOf4 = Reflection.typeOf(String.class);
                    this.L$0 = $this$get;
                    this.L$1 = session3;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(requestedSource3);
                    this.L$3 = targetUrl4;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(response);
                    this.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv2);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(status$iv6);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(message$iv2);
                    this.L$8 = SpillingKt.nullOutSpilledVariable($this$respond$iv2);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(message$iv2);
                    this.label = 5;
                    if ($this$respond$iv2.respond(message$iv2, new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf4), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 4:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 5:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 6:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 7:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 8:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e) {
            JobKt.ensureActive(getContext());
            BaseLogger baseLogger3 = this.this$0.log;
            baseLogger3.getTag();
            BaseLogger this_$iv$iv2 = baseLogger3;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str7 = "Proxy error for m3u8: " + targetUrl3;
            }
            if (DesktopHlsProxy.access$isTimeoutFailure(this.this$0, e)) {
                DesktopHlsProxy.access$markServerDead(this.this$0, "Timeout al cargar manifiesto HLS", session2);
                ApplicationCall $this$respond$iv6 = $this$get.getCall();
                HttpStatusCode status$iv7 = HttpStatusCode.Companion.getGatewayTimeout();
                $this$respond$iv6.getResponse().status(status$iv7);
                KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kTypeTypeOf2 = Reflection.typeOf(String.class);
                } catch (Throwable unused6) {
                    kTypeTypeOf2 = null;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable($this$get);
                this.L$1 = SpillingKt.nullOutSpilledVariable(session2);
                this.L$2 = SpillingKt.nullOutSpilledVariable(requestedSource2);
                this.L$3 = SpillingKt.nullOutSpilledVariable(targetUrl2);
                this.L$4 = SpillingKt.nullOutSpilledVariable(e);
                this.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv6);
                this.L$6 = SpillingKt.nullOutSpilledVariable(status$iv7);
                this.L$7 = SpillingKt.nullOutSpilledVariable("Upstream timeout");
                this.L$8 = SpillingKt.nullOutSpilledVariable($this$respond$iv6);
                this.L$9 = SpillingKt.nullOutSpilledVariable("Upstream timeout");
                this.L$10 = null;
                this.label = 7;
                if ($this$respond$iv6.respond("Upstream timeout", new TypeInfo(orCreateKotlinClass6, false, kTypeTypeOf2), (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            ApplicationCall $this$respond$iv7 = $this$get.getCall();
            HttpStatusCode status$iv8 = HttpStatusCode.Companion.getInternalServerError();
            Object message$iv3 = "Proxy error: " + e.getMessage();
            $this$respond$iv7.getResponse().status(status$iv8);
            KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(String.class);
            try {
                kTypeTypeOf = Reflection.typeOf(String.class);
            } catch (Throwable unused7) {
                kTypeTypeOf = null;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable($this$get);
            this.L$1 = SpillingKt.nullOutSpilledVariable(session);
            this.L$2 = SpillingKt.nullOutSpilledVariable(requestedSource);
            this.L$3 = SpillingKt.nullOutSpilledVariable(targetUrl);
            this.L$4 = SpillingKt.nullOutSpilledVariable(e);
            this.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv7);
            this.L$6 = SpillingKt.nullOutSpilledVariable(status$iv8);
            this.L$7 = SpillingKt.nullOutSpilledVariable(message$iv3);
            this.L$8 = SpillingKt.nullOutSpilledVariable($this$respond$iv7);
            this.L$9 = SpillingKt.nullOutSpilledVariable(message$iv3);
            this.L$10 = null;
            this.label = 8;
            if ($this$respond$iv7.respond(message$iv3, new TypeInfo(orCreateKotlinClass7, false, kTypeTypeOf), (Continuation) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((RoutingContext) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
