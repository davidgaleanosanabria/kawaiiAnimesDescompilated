package com.darkdeveloper.kawaiianimes.data.repository;

import defpackage.bj0;
import defpackage.e66;
import defpackage.fu2;
import defpackage.hib;
import defpackage.im3;
import defpackage.je2;
import defpackage.ll7;
import defpackage.of9;
import defpackage.qh8;
import defpackage.rz1;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\b\u0083\b\u0018\u0000 /2\u00020\u0001:\u000201B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bBG\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ>\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u001dJ\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u001dR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u001f¨\u00062"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;", "", "", "id", "sha256", "", "bytes", "", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameEffect;", "effects", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "seen0", "Lsf9;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;ILjava/util/List;Lsf9;)V", "self", "Lje2;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "Loab;", "write$Self$KawaiiAnimesKMP_composeApp", "(Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;Lje2;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getSha256", "I", "getBytes", "Ljava/util/List;", "getEffects", "Companion", "$serializer", "com/darkdeveloper/kawaiianimes/data/repository/c", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@of9
final /* data */ class RemoteFrameManifest {
    private final int bytes;
    private final List<RemoteFrameEffect> effects;
    private final String id;
    private final String sha256;
    public static final c Companion = new c();
    private static final yz5[] $childSerializers = {null, null, null, hib.D(e66.E, new b())};

    public /* synthetic */ RemoteFrameManifest(int i, String str, String str2, int i2, List list, sf9 sf9Var) {
        if (7 != (i & 7)) {
            qh8.L(RemoteFrameManifest$$serializer.INSTANCE.getDescriptor(), i, 7);
            throw null;
        }
        this.id = str;
        this.sha256 = str2;
        this.bytes = i2;
        if ((i & 8) == 0) {
            this.effects = im3.D;
        } else {
            this.effects = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new bj0(RemoteFrameEffect$$serializer.INSTANCE, (byte) 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteFrameManifest copy$default(RemoteFrameManifest remoteFrameManifest, String str, String str2, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = remoteFrameManifest.id;
        }
        if ((i2 & 2) != 0) {
            str2 = remoteFrameManifest.sha256;
        }
        if ((i2 & 4) != 0) {
            i = remoteFrameManifest.bytes;
        }
        if ((i2 & 8) != 0) {
            list = remoteFrameManifest.effects;
        }
        return remoteFrameManifest.copy(str, str2, i, list);
    }

    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(RemoteFrameManifest self, je2 output, SerialDescriptor serialDesc) {
        yz5[] yz5VarArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.sha256);
        output.encodeIntElement(serialDesc, 2, self.bytes);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !vc5.c(self.effects, im3.D)) {
            output.encodeSerializableElement(serialDesc, 3, (yf9) yz5VarArr[3].getValue(), self.effects);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSha256() {
        return this.sha256;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBytes() {
        return this.bytes;
    }

    public final List<RemoteFrameEffect> component4() {
        return this.effects;
    }

    public final RemoteFrameManifest copy(String id, String sha256, int bytes, List<RemoteFrameEffect> effects) {
        id.getClass();
        sha256.getClass();
        effects.getClass();
        return new RemoteFrameManifest(id, sha256, bytes, effects);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteFrameManifest)) {
            return false;
        }
        RemoteFrameManifest remoteFrameManifest = (RemoteFrameManifest) other;
        return vc5.c(this.id, remoteFrameManifest.id) && vc5.c(this.sha256, remoteFrameManifest.sha256) && this.bytes == remoteFrameManifest.bytes && vc5.c(this.effects, remoteFrameManifest.effects);
    }

    public final int getBytes() {
        return this.bytes;
    }

    public final List<RemoteFrameEffect> getEffects() {
        return this.effects;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSha256() {
        return this.sha256;
    }

    public int hashCode() {
        return this.effects.hashCode() + rz1.d(this.bytes, ll7.e(this.id.hashCode() * 31, 31, this.sha256), 31);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.sha256;
        int i = this.bytes;
        List<RemoteFrameEffect> list = this.effects;
        StringBuilder sbS = rz1.s("RemoteFrameManifest(id=", str, ", sha256=", str2, ", bytes=");
        sbS.append(i);
        sbS.append(", effects=");
        sbS.append(list);
        sbS.append(")");
        return sbS.toString();
    }

    public RemoteFrameManifest(String str, String str2, int i, List<RemoteFrameEffect> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.id = str;
        this.sha256 = str2;
        this.bytes = i;
        this.effects = list;
    }

    public /* synthetic */ RemoteFrameManifest(String str, String str2, int i, List list, int i2, fu2 fu2Var) {
        this(str, str2, i, (i2 & 8) != 0 ? im3.D : list);
    }
}
