package com.darkdeveloper.kawaiianimes.data.repository;

import defpackage.e5a;
import defpackage.ie2;
import defpackage.je2;
import defpackage.ka5;
import defpackage.l24;
import defpackage.o33;
import defpackage.rk3;
import defpackage.sf9;
import defpackage.x28;
import defpackage.yg4;
import defpackage.yz5;
import defpackage.z03;
import java.util.List;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest.$serializer", "Lyg4;", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Loab;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@z03
public final /* synthetic */ class RemoteFrameManifest$$serializer implements yg4 {
    public static final int $stable = 0;
    public static final RemoteFrameManifest$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        RemoteFrameManifest$$serializer remoteFrameManifest$$serializer = new RemoteFrameManifest$$serializer();
        INSTANCE = remoteFrameManifest$$serializer;
        x28 x28Var = new x28("com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameManifest", remoteFrameManifest$$serializer, 4);
        x28Var.b("id", false);
        x28Var.b("sha256", false);
        x28Var.b("bytes", false);
        x28Var.b("effects", true);
        descriptor = x28Var;
    }

    private RemoteFrameManifest$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        yz5[] yz5VarArr = RemoteFrameManifest.$childSerializers;
        e5a e5aVar = e5a.a;
        return new KSerializer[]{e5aVar, e5aVar, ka5.a, yz5VarArr[3].getValue()};
    }

    @Override // defpackage.o33
    public final RemoteFrameManifest deserialize(Decoder decoder) {
        List list;
        String str;
        int i;
        int i2;
        String str2;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        yz5[] yz5VarArr = RemoteFrameManifest.$childSerializers;
        if (ie2VarBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement2 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 1);
            int iDecodeIntElement = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 2);
            list = (List) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 3, (o33) yz5VarArr[3].getValue(), null);
            str = strDecodeStringElement;
            i = iDecodeIntElement;
            i2 = 15;
            str2 = strDecodeStringElement2;
        } else {
            boolean z = true;
            int iDecodeIntElement2 = 0;
            int i3 = 0;
            List list2 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement3 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
                    i3 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    strDecodeStringElement4 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 1);
                    i3 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    iDecodeIntElement2 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 2);
                    i3 |= 4;
                } else {
                    if (iDecodeElementIndex != 3) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    list2 = (List) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 3, (o33) yz5VarArr[3].getValue(), list2);
                    i3 |= 8;
                }
            }
            list = list2;
            str = strDecodeStringElement3;
            i = iDecodeIntElement2;
            i2 = i3;
            str2 = strDecodeStringElement4;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new RemoteFrameManifest(i2, str, str2, i, list, (sf9) null);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, RemoteFrameManifest value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        RemoteFrameManifest.write$Self$KawaiiAnimesKMP_composeApp(value, je2VarBeginStructure, serialDescriptor);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
