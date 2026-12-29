package com.darkdeveloper.kawaiianimes.data.remote.dns;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

/* JADX INFO: compiled from: DohResolver.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DnsAnswer.class */
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0083\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J'\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004J)\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001b\u0002\b*¢\u0006\u0002\b)R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0002¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010Ê\u0001\u0002\b.¨\u0006-"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsAnswer;", "", "type", "", "data", "", "ttl", "<init>", "(ILjava/lang/String;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()I", "Lkotlinx/serialization/SerialName;", "value", "getData$annotations", "getData", "()Ljava/lang/String;", "getTtl$annotations", "getTtl", "TTL", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;"})
final /* data */ class DnsAnswer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private final int type;
    private final String data;
    private final int ttl;

    private static /* synthetic */ void getType$annotations() {
    }

    private static /* synthetic */ void getData$annotations() {
    }

    private static /* synthetic */ void getTtl$annotations() {
    }

    private int component1() {
        return this.type;
    }

    private String component2() {
        return this.data;
    }

    private int component3() {
        return this.ttl;
    }

    private static DnsAnswer copy(int type, String data, int ttl) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new DnsAnswer(type, data, ttl);
    }

    public final String toString() {
        return "DnsAnswer(type=" + this.type + ", data=" + this.data + ", ttl=" + this.ttl + ")";
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.type) * 31) + this.data.hashCode()) * 31) + Integer.hashCode(this.ttl);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsAnswer)) {
            return false;
        }
        DnsAnswer dnsAnswer = (DnsAnswer) other;
        return this.type == dnsAnswer.type && Intrinsics.areEqual(this.data, dnsAnswer.data) && this.ttl == dnsAnswer.ttl;
    }

    /* JADX INFO: compiled from: DohResolver.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DnsAnswer$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsAnswer$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsAnswer;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DnsAnswer> serializer() {
            return DnsAnswer$$serializer.INSTANCE;
        }
    }

    private DnsAnswer(int type, String data, int ttl) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.type = type;
        this.data = data;
        this.ttl = ttl;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(DnsAnswer self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.type);
        output.encodeStringElement(serialDesc, 1, self.data);
        boolean z = output.shouldEncodeElementDefault(serialDesc, 2) || self.ttl != 0;
        if (z) {
            output.encodeIntElement(serialDesc, 2, self.ttl);
        }
    }

    public /* synthetic */ DnsAnswer(int seen0, int type, String data, int ttl) {
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, DnsAnswer$$serializer.INSTANCE.getDescriptor());
        }
        this.type = type;
        this.data = data;
        if ((seen0 & 4) == 0) {
            this.ttl = 0;
        } else {
            this.ttl = ttl;
        }
    }

    private /* synthetic */ DnsAnswer(int i, String str, int i2, int i3) {
        this(i, str, (i3 & 4) != 0 ? 0 : i2);
    }

    public final int getType() {
        return this.type;
    }

    public final String getData() {
        return this.data;
    }

    private int getTtl() {
        return this.ttl;
    }

    private static /* synthetic */ DnsAnswer copy$default$5650d6d4(DnsAnswer dnsAnswer, int i, String str, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = dnsAnswer.type;
        }
        if ((i3 & 2) != 0) {
            str = dnsAnswer.data;
        }
        if ((i3 & 4) != 0) {
            i2 = dnsAnswer.ttl;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "data");
        return new DnsAnswer(i, str2, i2);
    }
}
