package com.darkdeveloper.kawaiianimes.di;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Dns;

/* JADX INFO: compiled from: RuntimeDohDns.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/SystemFallbackDnsCall.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00010\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/di/SystemFallbackDnsCall;", "Lokhttp3/Dns$Call;", "primary", "systemDns", "Lokhttp3/Dns;", "<init>", "(Lokhttp3/Dns$Call;Lokhttp3/Dns;)V", "request", "Lokhttp3/Dns$Request;", "getRequest", "()Lokhttp3/Dns$Request;", "active", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlin.jvm.PlatformType", "enqueued", "Ljava/util/concurrent/atomic/AtomicBoolean;", "canceled", "complete", "enqueue", "", "callback", "Lokhttp3/Dns$Callback;", "cancel", "isCanceled", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nRuntimeDohDns.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeDohDns.kt\ncom/darkdeveloper/kawaiianimes/di/SystemFallbackDnsCall\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
final class SystemFallbackDnsCall implements Dns.Call {
    private final Dns.Call primary;
    private final Dns systemDns;
    private final Dns.Request request;
    private final AtomicReference<Dns.Call> active;
    private final AtomicBoolean enqueued;
    private final AtomicBoolean canceled;
    private final AtomicBoolean complete;

    public SystemFallbackDnsCall(Dns.Call primary, Dns systemDns) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(systemDns, "systemDns");
        this.primary = primary;
        this.systemDns = systemDns;
        this.request = this.primary.getRequest();
        this.active = new AtomicReference<>(this.primary);
        this.enqueued = new AtomicBoolean();
        this.canceled = new AtomicBoolean();
        this.complete = new AtomicBoolean();
    }

    public final Dns.Request getRequest() {
        return this.request;
    }

    public final void enqueue(final Dns.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.enqueued.compareAndSet(false, true)) {
            throw new IllegalStateException("already enqueued".toString());
        }
        this.primary.enqueue(new Dns.Callback() { // from class: com.darkdeveloper.kawaiianimes.di.SystemFallbackDnsCall$enqueue$listener$1
            public final void onRecords(Dns.Call call, boolean last, List<? extends Dns.Record> records) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(records, "records");
                if (call != this.this$0.active.get() || this.this$0.complete.get()) {
                    return;
                }
                if (last) {
                    this.this$0.complete.set(true);
                }
                callback.onRecords(this.this$0, last, records);
            }

            public final void onFailure(Dns.Call call, IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (call != this.this$0.active.get() || this.this$0.complete.get()) {
                    return;
                }
                if (call != this.this$0.primary || this.this$0.canceled.get()) {
                    this.this$0.complete.set(true);
                    callback.onFailure(this.this$0, e);
                    return;
                }
                Dns.Call fallback = this.this$0.systemDns.newCall(this.this$0.getRequest());
                this.this$0.active.set(fallback);
                if (this.this$0.canceled.get()) {
                    fallback.cancel();
                }
                fallback.enqueue(this);
            }
        });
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
}
