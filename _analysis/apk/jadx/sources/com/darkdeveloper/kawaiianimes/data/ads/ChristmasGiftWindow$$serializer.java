package com.darkdeveloper.kawaiianimes.data.ads;

import defpackage.bi6;
import defpackage.e5a;
import defpackage.ie2;
import defpackage.je2;
import defpackage.l24;
import defpackage.rk3;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow.$serializer", "Lyg4;", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Loab;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftWindow;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@z03
public final /* synthetic */ class ChristmasGiftWindow$$serializer implements yg4 {
    public static final int $stable = 0;
    public static final ChristmasGiftWindow$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        ChristmasGiftWindow$$serializer christmasGiftWindow$$serializer = new ChristmasGiftWindow$$serializer();
        INSTANCE = christmasGiftWindow$$serializer;
        x28 x28Var = new x28("com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftWindow", christmasGiftWindow$$serializer, 4);
        x28Var.b("id", false);
        x28Var.b("reminder_at_ms", false);
        x28Var.b("starts_at_ms", false);
        x28Var.b("ends_at_ms", false);
        descriptor = x28Var;
    }

    private ChristmasGiftWindow$$serializer() {
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        bi6 bi6Var = bi6.a;
        return new KSerializer[]{e5a.a, bi6Var, bi6Var, bi6Var};
    }

    @Override // defpackage.o33
    public final ChristmasGiftWindow deserialize(Decoder decoder) {
        String str;
        long jDecodeLongElement;
        long j;
        long j2;
        int i;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        if (ie2VarBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
            long jDecodeLongElement2 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 1);
            long jDecodeLongElement3 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 2);
            str = strDecodeStringElement;
            jDecodeLongElement = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 3);
            j = jDecodeLongElement2;
            j2 = jDecodeLongElement3;
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            long jDecodeLongElement4 = 0;
            long jDecodeLongElement5 = 0;
            long jDecodeLongElement6 = 0;
            String strDecodeStringElement2 = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement2 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    jDecodeLongElement4 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 1);
                    i2 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    jDecodeLongElement5 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 2);
                    i2 |= 4;
                } else {
                    if (iDecodeElementIndex != 3) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    jDecodeLongElement6 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 3);
                    i2 |= 8;
                }
            }
            str = strDecodeStringElement2;
            jDecodeLongElement = jDecodeLongElement6;
            j = jDecodeLongElement4;
            j2 = jDecodeLongElement5;
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new ChristmasGiftWindow(i, str, j, j2, jDecodeLongElement, null);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, ChristmasGiftWindow value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        ChristmasGiftWindow.write$Self$KawaiiAnimesKMP_composeApp(value, je2VarBeginStructure, serialDescriptor);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
