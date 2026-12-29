/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.DebugProbesKt
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CancellableContinuation
 *  kotlinx.coroutines.CancellableContinuationImpl
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  okhttp3.Call
 *  okhttp3.Callback
 *  okhttp3.OkHttpClient
 *  okhttp3.OkHttpClient$Builder
 *  okhttp3.Request$Builder
 *  okhttp3.Response
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.cast.DesktopCastManager;
import com.darkdeveloper.kawaiianimes.data.cast.DlnaController;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\f\u0012\b\b\r\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u000b"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaDescriptionProbe;", "", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "inspect", "Lcom/darkdeveloper/kawaiianimes/data/cast/DlnaController;", "location", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class DlnaDescriptionProbe {
    private final OkHttpClient client = new OkHttpClient.Builder().connectTimeout(5L, TimeUnit.SECONDS).readTimeout(5L, TimeUnit.SECONDS).callTimeout(10L, TimeUnit.SECONDS).build();
    @JvmField
    private static int $stable;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     * WARNING - void declaration
     */
    public final Object inspect$176a1fff(String location, DesktopCastManager.probeDevice.1 $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super DlnaController>, Object>(this, (String)var1_1, null){
            private DlnaDescriptionProbe L$0$5f790d9c;
            private Object L$1;
            private int label;
            private /* synthetic */ DlnaDescriptionProbe this$0;
            private /* synthetic */ String $location;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$location = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var2_3 = this.this$0;
                        var3_4 = this.$location;
                        this.L$0$5f790d9c = var2_3;
                        this.L$1 = var3_4;
                        this.label = 1;
                        uCont$iv = (Continuation)this;
                        cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted((Continuation)uCont$iv), 1);
                        cancellable$iv.initCancellability();
                        continuation = (CancellableContinuation)cancellable$iv;
                        call = DlnaDescriptionProbe.access$getClient$p((DlnaDescriptionProbe)var2_3).newCall(new Request.Builder().url(var3_4).build());
                        continuation.invokeOnCancellation((Function1)new Function1<Throwable, Unit>(call){
                            private /* synthetic */ Call $call;
                            {
                                void var1_1;
                                this.$call = var1_1;
                            }

                            private void invoke$786b7c60() {
                                this.$call.cancel();
                            }
                        });
                        var2_3.enqueue(new Callback((CancellableContinuation<? super String>)continuation){
                            private /* synthetic */ CancellableContinuation<String> $continuation;
                            {
                                void var1_1;
                                this.$continuation = var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final void onFailure(Call call, IOException e) {
                                Intrinsics.checkNotNullParameter((Object)call, (String)"call");
                                Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                                if (!this.$continuation.isCancelled()) {
                                    void var2_2;
                                    ((Continuation)this.$continuation).resumeWith(Result.constructor-impl((Object)ResultKt.createFailure((Throwable)((Throwable)var2_2))));
                                }
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final void onResponse(Call call, Response response2) {
                                Intrinsics.checkNotNullParameter((Object)call, (String)"call");
                                Intrinsics.checkNotNullParameter((Object)response2, (String)"response");
                                try {
                                    String string2;
                                    Throwable throwable;
                                    call = (Closeable)((Object)throwable);
                                    throwable = null;
                                    try {
                                        Response it = (Response)call;
                                        if (!it.isSuccessful()) {
                                            throw new IOException("HTTP " + it.code());
                                        }
                                        string2 = string2.body().string();
                                    }
                                    catch (Throwable throwable2) {
                                        try {
                                            Throwable throwable3 = throwable2;
                                            throwable = throwable2;
                                            throw throwable3;
                                        }
                                        catch (Throwable throwable4) {
                                            CloseableKt.closeFinally((Closeable)call, (Throwable)throwable);
                                            throw throwable4;
                                        }
                                    }
                                    CloseableKt.closeFinally((Closeable)call, null);
                                    String body = string2;
                                    ((Continuation)this.$continuation).resumeWith(Result.constructor-impl((Object)body));
                                    return;
                                }
                                catch (Exception e) {
                                    if (!this.$continuation.isCancelled()) {
                                        void var1_2;
                                        ((Continuation)this.$continuation).resumeWith(Result.constructor-impl((Object)ResultKt.createFailure((Throwable)((Throwable)var1_2))));
                                    }
                                    return;
                                }
                            }
                        });
                        v0 = cancellable$iv.getResult();
                        if (v0 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended((Continuation)((Continuation)this));
                        }
                        v1 = v0;
                        if (v0 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl30
                    }
                    case 1: {
                        (String)this.L$1;
                        ResultKt.throwOnFailure((Object)cancellable$iv);
                        v1 = cancellable$iv;
lbl30:
                        // 2 sources

                        xml = (String)v1;
                        var2_3 = new DlnaController();
                        var3_4 = this.$location;
                        var4_5 = var2_3;
                        var4_5.connectDescription$KawaiiAnimesKMP_composeApp(var3_4, (String)var1_1);
                        return var2_3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super DlnaController> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var2_2);
    }

    public static final /* synthetic */ OkHttpClient access$getClient$p(DlnaDescriptionProbe $this) {
        return $this.client;
    }
}

