package com.darkdeveloper.kawaiianimes.ui.navigation;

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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey.$serializer", "Lyg4;", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Loab;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/darkdeveloper/kawaiianimes/ui/navigation/LanguageSelectionKey;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@z03
public final /* synthetic */ class LanguageSelectionKey$$serializer implements yg4 {
    public static final int $stable = 0;
    public static final LanguageSelectionKey$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        LanguageSelectionKey$$serializer languageSelectionKey$$serializer = new LanguageSelectionKey$$serializer();
        INSTANCE = languageSelectionKey$$serializer;
        x28 x28Var = new x28("com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey", languageSelectionKey$$serializer, 2);
        x28Var.b("animeId", false);
        x28Var.b("episodeNumber", false);
        descriptor = x28Var;
    }

    private LanguageSelectionKey$$serializer() {
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        ka5 ka5Var = ka5.a;
        return new KSerializer[]{ka5Var, ka5Var};
    }

    @Override // defpackage.o33
    public final LanguageSelectionKey deserialize(Decoder decoder) {
        int iDecodeIntElement;
        int iDecodeIntElement2;
        int i;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        sf9 sf9Var = null;
        if (ie2VarBeginStructure.decodeSequentially()) {
            iDecodeIntElement = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 0);
            iDecodeIntElement2 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 1);
            i = 3;
        } else {
            boolean z = true;
            iDecodeIntElement = 0;
            int iDecodeIntElement3 = 0;
            int i2 = 0;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    iDecodeIntElement = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 0);
                    i2 |= 1;
                } else {
                    if (iDecodeElementIndex != 1) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    iDecodeIntElement3 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 1);
                    i2 |= 2;
                }
            }
            iDecodeIntElement2 = iDecodeIntElement3;
            i = i2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new LanguageSelectionKey(i, iDecodeIntElement, iDecodeIntElement2, sf9Var);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, LanguageSelectionKey value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        LanguageSelectionKey.write$Self$KawaiiAnimesKMP_composeApp(value, je2VarBeginStructure, serialDescriptor);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
