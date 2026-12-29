package com.darkdeveloper.kawaiianimes.domain.model;

import defpackage.a51;
import defpackage.bi6;
import defpackage.e5a;
import defpackage.ie2;
import defpackage.je2;
import defpackage.ka5;
import defpackage.l24;
import defpackage.rk3;
import defpackage.sf9;
import defpackage.x28;
import defpackage.yg4;
import defpackage.z03;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/darkdeveloper/kawaiianimes/domain/model/WatchProgress.$serializer", "Lyg4;", "Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Loab;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/darkdeveloper/kawaiianimes/domain/model/WatchProgress;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@z03
public final /* synthetic */ class WatchProgress$$serializer implements yg4 {
    public static final int $stable = 0;
    public static final WatchProgress$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        WatchProgress$$serializer watchProgress$$serializer = new WatchProgress$$serializer();
        INSTANCE = watchProgress$$serializer;
        x28 x28Var = new x28("com.darkdeveloper.kawaiianimes.domain.model.WatchProgress", watchProgress$$serializer, 7);
        x28Var.b("episodeId", false);
        x28Var.b("animeId", false);
        x28Var.b("episodeNumber", false);
        x28Var.b("positionMs", false);
        x28Var.b("durationMs", false);
        x28Var.b("completed", true);
        x28Var.b("updatedAt", false);
        descriptor = x28Var;
    }

    private WatchProgress$$serializer() {
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        ka5 ka5Var = ka5.a;
        bi6 bi6Var = bi6.a;
        return new KSerializer[]{ka5Var, ka5Var, ka5Var, bi6Var, bi6Var, a51.a, e5a.a};
    }

    @Override // defpackage.o33
    public final WatchProgress deserialize(Decoder decoder) {
        int i;
        String strDecodeStringElement;
        boolean z;
        long j;
        int i2;
        int i3;
        long j2;
        int i4;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        if (ie2VarBeginStructure.decodeSequentially()) {
            int iDecodeIntElement = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 0);
            int iDecodeIntElement2 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 1);
            int iDecodeIntElement3 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 2);
            long jDecodeLongElement = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 3);
            long jDecodeLongElement2 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 4);
            boolean zDecodeBooleanElement = ie2VarBeginStructure.decodeBooleanElement(serialDescriptor, 5);
            i = iDecodeIntElement;
            strDecodeStringElement = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 6);
            z = zDecodeBooleanElement;
            j = jDecodeLongElement2;
            i2 = iDecodeIntElement3;
            i3 = iDecodeIntElement2;
            j2 = jDecodeLongElement;
            i4 = 127;
        } else {
            boolean z2 = true;
            boolean zDecodeBooleanElement2 = false;
            int iDecodeIntElement4 = 0;
            int iDecodeIntElement5 = 0;
            int i5 = 0;
            long jDecodeLongElement3 = 0;
            long jDecodeLongElement4 = 0;
            String strDecodeStringElement2 = null;
            int iDecodeIntElement6 = 0;
            while (z2) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        break;
                    case 0:
                        iDecodeIntElement6 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 0);
                        i5 |= 1;
                        break;
                    case 1:
                        iDecodeIntElement5 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 1);
                        i5 |= 2;
                        break;
                    case 2:
                        iDecodeIntElement4 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 2);
                        i5 |= 4;
                        break;
                    case 3:
                        jDecodeLongElement4 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 3);
                        i5 |= 8;
                        break;
                    case 4:
                        jDecodeLongElement3 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 4);
                        i5 |= 16;
                        break;
                    case 5:
                        zDecodeBooleanElement2 = ie2VarBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                        i5 |= 32;
                        break;
                    case 6:
                        strDecodeStringElement2 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 6);
                        i5 |= 64;
                        break;
                    default:
                        l24.g(iDecodeElementIndex);
                        return null;
                }
            }
            i = iDecodeIntElement6;
            strDecodeStringElement = strDecodeStringElement2;
            z = zDecodeBooleanElement2;
            j = jDecodeLongElement3;
            i2 = iDecodeIntElement4;
            i3 = iDecodeIntElement5;
            j2 = jDecodeLongElement4;
            i4 = i5;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new WatchProgress(i4, i, i3, i2, j2, j, z, strDecodeStringElement, (sf9) null);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, WatchProgress value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        WatchProgress.write$Self$KawaiiAnimesKMP_composeApp(value, je2VarBeginStructure, serialDescriptor);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
