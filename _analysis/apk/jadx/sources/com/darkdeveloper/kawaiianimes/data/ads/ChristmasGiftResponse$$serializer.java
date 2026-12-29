package com.darkdeveloper.kawaiianimes.data.ads;

import defpackage.bi6;
import defpackage.ie2;
import defpackage.je2;
import defpackage.l24;
import defpackage.rk3;
import defpackage.sf9;
import defpackage.sm2;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse.$serializer", "Lyg4;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Loab;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@z03
public final /* synthetic */ class ChristmasGiftResponse$$serializer implements yg4 {
    public static final int $stable = 0;
    public static final ChristmasGiftResponse$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        ChristmasGiftResponse$$serializer christmasGiftResponse$$serializer = new ChristmasGiftResponse$$serializer();
        INSTANCE = christmasGiftResponse$$serializer;
        x28 x28Var = new x28("com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftResponse", christmasGiftResponse$$serializer, 2);
        x28Var.b("server_time_ms", false);
        x28Var.b("event", true);
        descriptor = x28Var;
    }

    private ChristmasGiftResponse$$serializer() {
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{bi6.a, sm2.s(ChristmasGiftWindow$$serializer.INSTANCE)};
    }

    @Override // defpackage.o33
    public final ChristmasGiftResponse deserialize(Decoder decoder) {
        ChristmasGiftWindow christmasGiftWindow;
        int i;
        long j;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        if (ie2VarBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 0);
            christmasGiftWindow = (ChristmasGiftWindow) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, ChristmasGiftWindow$$serializer.INSTANCE, null);
            i = 3;
            j = jDecodeLongElement;
        } else {
            boolean z = true;
            christmasGiftWindow = null;
            long jDecodeLongElement2 = 0;
            int i2 = 0;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    jDecodeLongElement2 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 0);
                    i2 |= 1;
                } else {
                    if (iDecodeElementIndex != 1) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    christmasGiftWindow = (ChristmasGiftWindow) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, ChristmasGiftWindow$$serializer.INSTANCE, christmasGiftWindow);
                    i2 |= 2;
                }
            }
            i = i2;
            j = jDecodeLongElement2;
        }
        ChristmasGiftWindow christmasGiftWindow2 = christmasGiftWindow;
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new ChristmasGiftResponse(i, j, christmasGiftWindow2, (sf9) null);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, ChristmasGiftResponse value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        ChristmasGiftResponse.write$Self$KawaiiAnimesKMP_composeApp(value, je2VarBeginStructure, serialDescriptor);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
