package com.darkdeveloper.kawaiianimes.ui.navigation;

import defpackage.e5a;
import defpackage.ie2;
import defpackage.je2;
import defpackage.ka5;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey.$serializer", "Lyg4;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Loab;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@z03
public final /* synthetic */ class PlayerKey$$serializer implements yg4 {
    public static final int $stable = 0;
    public static final PlayerKey$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        PlayerKey$$serializer playerKey$$serializer = new PlayerKey$$serializer();
        INSTANCE = playerKey$$serializer;
        x28 x28Var = new x28("com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey", playerKey$$serializer, 4);
        x28Var.b("animeId", false);
        x28Var.b("episodeNumber", false);
        x28Var.b("languageCode", false);
        x28Var.b("offlineLocalPath", true);
        descriptor = x28Var;
    }

    private PlayerKey$$serializer() {
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        e5a e5aVar = e5a.a;
        KSerializer kSerializerS = sm2.s(e5aVar);
        ka5 ka5Var = ka5.a;
        return new KSerializer[]{ka5Var, ka5Var, e5aVar, kSerializerS};
    }

    @Override // defpackage.o33
    public final PlayerKey deserialize(Decoder decoder) {
        int iDecodeIntElement;
        String str;
        String str2;
        int i;
        int i2;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        if (ie2VarBeginStructure.decodeSequentially()) {
            iDecodeIntElement = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 0);
            int iDecodeIntElement2 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 1);
            String strDecodeStringElement = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 2);
            str = (String) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, e5a.a, null);
            str2 = strDecodeStringElement;
            i = iDecodeIntElement2;
            i2 = 15;
        } else {
            boolean z = true;
            iDecodeIntElement = 0;
            int iDecodeIntElement3 = 0;
            int i3 = 0;
            String str3 = null;
            String strDecodeStringElement2 = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    iDecodeIntElement = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 0);
                    i3 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    iDecodeIntElement3 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 1);
                    i3 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    strDecodeStringElement2 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 2);
                    i3 |= 4;
                } else {
                    if (iDecodeElementIndex != 3) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    str3 = (String) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, e5a.a, str3);
                    i3 |= 8;
                }
            }
            str = str3;
            str2 = strDecodeStringElement2;
            i = iDecodeIntElement3;
            i2 = i3;
        }
        int i4 = iDecodeIntElement;
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new PlayerKey(i2, i4, i, str2, str, (sf9) null);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, PlayerKey value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        PlayerKey.write$Self$KawaiiAnimesKMP_composeApp(value, je2VarBeginStructure, serialDescriptor);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
