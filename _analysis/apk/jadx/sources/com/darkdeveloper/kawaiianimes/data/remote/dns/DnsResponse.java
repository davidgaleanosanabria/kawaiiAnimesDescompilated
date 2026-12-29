package com.darkdeveloper.kawaiianimes.data.remote.dns;

import defpackage.bj0;
import defpackage.e66;
import defpackage.fu2;
import defpackage.hib;
import defpackage.je2;
import defpackage.of9;
import defpackage.sf9;
import defpackage.vc5;
import defpackage.yf9;
import defpackage.yz5;
import java.util.List;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0083\b\u0018\u0000 +2\u00020\u0001:\u0002,-B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J,\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0017J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010(\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u0019¨\u0006."}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsResponse;", "", "", "status", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsAnswer;", "answers", "<init>", "(ILjava/util/List;)V", "seen0", "Lsf9;", "serializationConstructorMarker", "(IILjava/util/List;Lsf9;)V", "self", "Lje2;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "Loab;", "write$Self$KawaiiAnimesKMP_composeApp", "(Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsResponse;Lje2;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()I", "component2", "()Ljava/util/List;", "copy", "(ILjava/util/List;)Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DnsResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getStatus", "getStatus$annotations", "()V", "Ljava/util/List;", "getAnswers", "getAnswers$annotations", "Companion", "$serializer", "com/darkdeveloper/kawaiianimes/data/remote/dns/c", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@of9
final /* data */ class DnsResponse {
    private final List<DnsAnswer> answers;
    private final int status;
    public static final c Companion = new c();
    private static final yz5[] $childSerializers = {null, hib.D(e66.E, new b())};

    public /* synthetic */ DnsResponse(int i, int i2, List list, sf9 sf9Var) {
        this.status = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.answers = null;
        } else {
            this.answers = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new bj0(DnsAnswer$$serializer.INSTANCE, (byte) 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DnsResponse copy$default(DnsResponse dnsResponse, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dnsResponse.status;
        }
        if ((i2 & 2) != 0) {
            list = dnsResponse.answers;
        }
        return dnsResponse.copy(i, list);
    }

    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(DnsResponse self, je2 output, SerialDescriptor serialDesc) {
        yz5[] yz5VarArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.status != 0) {
            output.encodeIntElement(serialDesc, 0, self.status);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.answers != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, (yf9) yz5VarArr[1].getValue(), self.answers);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final List<DnsAnswer> component2() {
        return this.answers;
    }

    public final DnsResponse copy(int status, List<DnsAnswer> answers) {
        return new DnsResponse(status, answers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsResponse)) {
            return false;
        }
        DnsResponse dnsResponse = (DnsResponse) other;
        return this.status == dnsResponse.status && vc5.c(this.answers, dnsResponse.answers);
    }

    public final List<DnsAnswer> getAnswers() {
        return this.answers;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        List<DnsAnswer> list = this.answers;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "DnsResponse(status=" + this.status + ", answers=" + this.answers + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DnsResponse() {
        this(0, (List) null, 3, (fu2) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ void getAnswers$annotations() {
    }

    public static /* synthetic */ void getStatus$annotations() {
    }

    public DnsResponse(int i, List<DnsAnswer> list) {
        this.status = i;
        this.answers = list;
    }

    public /* synthetic */ DnsResponse(int i, List list, int i2, fu2 fu2Var) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : list);
    }
}
