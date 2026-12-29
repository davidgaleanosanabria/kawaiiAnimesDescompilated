/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dns;

import com.darkdeveloper.kawaiianimes.data.remote.dns.DnsAnswer;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DnsAnswer$;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DnsResponse$;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0083\b\u0018\u0000 +2\u00020\u0001:\u0002*+B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\u0007\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J%\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001f\u001a\u00020 H\u00d6\u0081\u0004J)\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001b\u0002\b)\u00a2\u0006\u0002\b(R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R2\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004r\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0017\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0016\u00ca\u0001\u0002\b-\u00a8\u0006,"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsResponse;", "", "status", "", "answers", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsAnswer;", "<init>", "(ILjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStatus$annotations", "()V", "getStatus", "()I", "Lkotlinx/serialization/SerialName;", "value", "Status", "getAnswers$annotations", "getAnswers", "()Ljava/util/List;", "Answer", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;"})
final class DnsResponse {
    public static final Companion Companion = new Companion(0);
    private final int status;
    private final List<DnsAnswer> answers;
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;

    /*
     * WARNING - void declaration
     */
    private DnsResponse(int status, List<DnsAnswer> answers) {
        void var2_2;
        void var1_1;
        this.status = var1_1;
        this.answers = var2_2;
    }

    private /* synthetic */ DnsResponse(int n, List list, int n2) {
        this(0, null);
    }

    private int getStatus() {
        return this.status;
    }

    private static /* synthetic */ void getStatus$annotations() {
    }

    public final List<DnsAnswer> getAnswers() {
        return this.answers;
    }

    private static /* synthetic */ void getAnswers$annotations() {
    }

    private int component1() {
        return this.status;
    }

    private List<DnsAnswer> component2() {
        return this.answers;
    }

    /*
     * WARNING - void declaration
     */
    private static DnsResponse copy(int status, List<DnsAnswer> answers) {
        void var1_1;
        int n;
        return new DnsResponse(n, (List<DnsAnswer>)var1_1);
    }

    private static /* synthetic */ DnsResponse copy$default$797731ca(DnsResponse dnsResponse, int n, List list, int n2) {
        if ((n2 & 1) != 0) {
            n = dnsResponse.status;
        }
        if ((n2 & 2) != 0) {
            list = dnsResponse.answers;
        }
        List<DnsAnswer> list2 = list;
        int n3 = n;
        return new DnsResponse(n3, list2);
    }

    public final String toString() {
        return "DnsResponse(status=" + this.status + ", answers=" + this.answers + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.status);
        n = n * 31 + (this.answers == null ? 0 : ((Object)this.answers).hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        DnsResponse dnsResponse;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsResponse)) {
            return false;
        }
        dnsResponse = dnsResponse;
        if (this.status != dnsResponse.status) {
            return false;
        }
        return Intrinsics.areEqual(this.answers, dnsResponse.answers);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(DnsResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : self.status != 0) {
            output.encodeIntElement(serialDesc, 0, self.status);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : self.answers != null) {
            DnsResponse dnsResponse;
            void var2_2;
            void var1_1;
            var1_1.encodeNullableSerializableElement((SerialDescriptor)var2_2, 1, (SerializationStrategy)lazyArray[1].getValue(), dnsResponse.answers);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ DnsResponse(int seen0, int status, List answers) {
        void var3_3;
        void var1_1;
        void var2_2;
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)0, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.status = (seen0 & 1) == 0 ? 0 : var2_2;
        if ((var1_1 & 2) == 0) {
            this.answers = null;
            return;
        }
        this.answers = var3_3;
    }

    public DnsResponse() {
        this(0, null, 3);
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[2];
        Lazy[] lazyArray2 = lazyArray;
        lazyArray[0] = null;
        lazyArray2[1] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)DnsAnswer$.serializer.INSTANCE));
        $childSerializers = lazyArray2;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsResponse;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public final KSerializer<DnsResponse> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

