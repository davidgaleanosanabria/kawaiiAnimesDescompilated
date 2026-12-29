/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  okhttp3.Dns
 *  okhttp3.Dns$Call
 *  okhttp3.Dns$Callback
 *  okhttp3.Dns$Record
 *  okhttp3.Dns$Request
 */
package com.darkdeveloper.kawaiianimes.di;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Dns;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00010\u00010\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/di/SystemFallbackDnsCall;", "Lokhttp3/Dns$Call;", "primary", "systemDns", "Lokhttp3/Dns;", "<init>", "(Lokhttp3/Dns$Call;Lokhttp3/Dns;)V", "request", "Lokhttp3/Dns$Request;", "getRequest", "()Lokhttp3/Dns$Request;", "active", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlin.jvm.PlatformType", "enqueued", "Ljava/util/concurrent/atomic/AtomicBoolean;", "canceled", "complete", "enqueue", "", "callback", "Lokhttp3/Dns$Callback;", "cancel", "isCanceled", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nRuntimeDohDns.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeDohDns.kt\ncom/darkdeveloper/kawaiianimes/di/SystemFallbackDnsCall\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
final class SystemFallbackDnsCall
implements Dns.Call {
    private final Dns.Call primary;
    private final Dns systemDns;
    private final Dns.Request request;
    private final AtomicReference<Dns.Call> active;
    private final AtomicBoolean enqueued;
    private final AtomicBoolean canceled;
    private final AtomicBoolean complete;

    /*
     * WARNING - void declaration
     */
    public SystemFallbackDnsCall(Dns.Call primary, Dns systemDns) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)primary, (String)"primary");
        Intrinsics.checkNotNullParameter((Object)systemDns, (String)"systemDns");
        this.primary = var1_1;
        this.systemDns = var2_2;
        this.request = this.primary.getRequest();
        this.active = new AtomicReference<Dns.Call>(this.primary);
        this.enqueued = new AtomicBoolean();
        this.canceled = new AtomicBoolean();
        this.complete = new AtomicBoolean();
    }

    public final Dns.Request getRequest() {
        return this.request;
    }

    /*
     * WARNING - void declaration
     */
    public final void enqueue(Dns.Callback callback) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)callback, (String)"callback");
        if (!this.enqueued.compareAndSet(false, true)) {
            callback = "already enqueued";
            throw new IllegalStateException(callback.toString());
        }
        Dns.Callback listener2 = new Dns.Callback(this, (Dns.Callback)callback){
            private /* synthetic */ SystemFallbackDnsCall this$0;
            private /* synthetic */ Dns.Callback $callback;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$callback = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            public final void onRecords(Dns.Call call, boolean last, List<? extends Dns.Record> records) {
                void var3_3;
                void var2_2;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)call, (String)"call");
                Intrinsics.checkNotNullParameter(records, (String)"records");
                if (var1_1 != SystemFallbackDnsCall.access$getActive$p(this.this$0).get() || SystemFallbackDnsCall.access$getComplete$p(this.this$0).get()) {
                    return;
                }
                if (last) {
                    SystemFallbackDnsCall.access$getComplete$p(this.this$0).set(true);
                }
                this.$callback.onRecords((Dns.Call)this.this$0, (boolean)var2_2, (List)var3_3);
            }

            /*
             * WARNING - void declaration
             */
            public final void onFailure(Dns.Call call, IOException e) {
                void var2_2;
                Intrinsics.checkNotNullParameter((Object)call, (String)"call");
                Intrinsics.checkNotNullParameter((Object)e, (String)"e");
                if (call != SystemFallbackDnsCall.access$getActive$p(this.this$0).get() || SystemFallbackDnsCall.access$getComplete$p(this.this$0).get()) {
                    return;
                }
                if (call == SystemFallbackDnsCall.access$getPrimary$p(this.this$0) && !SystemFallbackDnsCall.access$getCanceled$p(this.this$0).get()) {
                    void var1_1;
                    Dns.Call fallback = SystemFallbackDnsCall.access$getSystemDns$p(this.this$0).newCall(this.this$0.getRequest());
                    SystemFallbackDnsCall.access$getActive$p(this.this$0).set(fallback);
                    if (SystemFallbackDnsCall.access$getCanceled$p(this.this$0).get()) {
                        fallback.cancel();
                    }
                    var1_1.enqueue((Dns.Callback)this);
                    return;
                }
                SystemFallbackDnsCall.access$getComplete$p(this.this$0).set(true);
                this.$callback.onFailure((Dns.Call)this.this$0, (IOException)var2_2);
            }
        };
        this.primary.enqueue((Dns.Callback)var1_1);
    }

    public final void cancel() {
        if (!this.complete.get()) {
            this.canceled.set(true);
            this.active.get().cancel();
        }
    }

    public final boolean isCanceled() {
        return this.canceled.get();
    }

    public static final /* synthetic */ AtomicReference access$getActive$p(SystemFallbackDnsCall $this) {
        return $this.active;
    }

    public static final /* synthetic */ AtomicBoolean access$getComplete$p(SystemFallbackDnsCall $this) {
        return $this.complete;
    }

    public static final /* synthetic */ Dns.Call access$getPrimary$p(SystemFallbackDnsCall $this) {
        return $this.primary;
    }

    public static final /* synthetic */ AtomicBoolean access$getCanceled$p(SystemFallbackDnsCall $this) {
        return $this.canceled;
    }

    public static final /* synthetic */ Dns access$getSystemDns$p(SystemFallbackDnsCall $this) {
        return $this.systemDns;
    }
}

