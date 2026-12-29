/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dns;

import com.darkdeveloper.kawaiianimes.data.remote.dns.DnsAnswer$;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0083\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\u0007\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010 \u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010!\u001a\u00020\u0005H\u00d6\u0081\u0004J)\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001b\u0002\b*\u00a2\u0006\u0002\b)R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0002\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010\u00ca\u0001\u0002\b.\u00a8\u0006-"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsAnswer;", "", "type", "", "data", "", "ttl", "<init>", "(ILjava/lang/String;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType$annotations", "()V", "getType", "()I", "Lkotlinx/serialization/SerialName;", "value", "getData$annotations", "getData", "()Ljava/lang/String;", "getTtl$annotations", "getTtl", "TTL", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;"})
final class DnsAnswer {
    public static final Companion Companion = new Companion(0);
    private final int type;
    private final String data;
    private final int ttl;

    /*
     * WARNING - void declaration
     */
    private DnsAnswer(int type, String data, int ttl) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        this.type = var1_1;
        this.data = var2_2;
        this.ttl = var3_3;
    }

    private /* synthetic */ DnsAnswer(int n, String string2, int n2, int n3) {
        if ((n3 & 4) != 0) {
            n2 = 0;
        }
        this(n, string2, n2);
    }

    public final int getType() {
        return this.type;
    }

    private static /* synthetic */ void getType$annotations() {
    }

    public final String getData() {
        return this.data;
    }

    private static /* synthetic */ void getData$annotations() {
    }

    private int getTtl() {
        return this.ttl;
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

    /*
     * WARNING - void declaration
     */
    private static DnsAnswer copy(int type, String data, int ttl) {
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        return new DnsAnswer(n, (String)var1_1, (int)var2_2);
    }

    private static /* synthetic */ DnsAnswer copy$default$5650d6d4(DnsAnswer dnsAnswer, int n, String string2, int n2, int n3) {
        if ((n3 & 1) != 0) {
            n = dnsAnswer.type;
        }
        if ((n3 & 2) != 0) {
            string2 = dnsAnswer.data;
        }
        if ((n3 & 4) != 0) {
            n2 = dnsAnswer.ttl;
        }
        int n4 = n2;
        String string3 = string2;
        int n5 = n;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"data");
        return new DnsAnswer(n5, string3, n4);
    }

    public final String toString() {
        return "DnsAnswer(type=" + this.type + ", data=" + this.data + ", ttl=" + this.ttl + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.type);
        n = n * 31 + this.data.hashCode();
        n = n * 31 + Integer.hashCode(this.ttl);
        return n;
    }

    public final boolean equals(Object other) {
        DnsAnswer dnsAnswer;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsAnswer)) {
            return false;
        }
        dnsAnswer = dnsAnswer;
        if (this.type != dnsAnswer.type) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.data, (Object)dnsAnswer.data)) {
            return false;
        }
        return this.ttl == dnsAnswer.ttl;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(DnsAnswer self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.type);
        output.encodeStringElement(serialDesc, 1, self.data);
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : self.ttl != 0) {
            DnsAnswer dnsAnswer;
            void var2_2;
            void var1_1;
            var1_1.encodeIntElement((SerialDescriptor)var2_2, 2, dnsAnswer.ttl);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ DnsAnswer(int seen0, int type, String data, int ttl) {
        void var1_1;
        void var3_3;
        void var2_2;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)3, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.type = var2_2;
        this.data = var3_3;
        if ((var1_1 & 4) == 0) {
            this.ttl = 0;
            return;
        }
        this.ttl = ttl;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsAnswer$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsAnswer;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<DnsAnswer> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

