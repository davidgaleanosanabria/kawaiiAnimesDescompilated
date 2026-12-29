package com.darkdeveloper.kawaiianimes.domain.model;

import defpackage.a51;
import defpackage.e5a;
import defpackage.ie2;
import defpackage.je2;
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
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance.$serializer", "Lyg4;", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Loab;", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@z03
public final /* synthetic */ class ProfileAppearance$$serializer implements yg4 {
    public static final int $stable = 0;
    public static final ProfileAppearance$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        ProfileAppearance$$serializer profileAppearance$$serializer = new ProfileAppearance$$serializer();
        INSTANCE = profileAppearance$$serializer;
        x28 x28Var = new x28("com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance", profileAppearance$$serializer, 5);
        x28Var.b("avatar_frame_id", true);
        x28Var.b("name_style_id", true);
        x28Var.b("name_colors", true);
        x28Var.b("name_effect_id", true);
        x28Var.b("animations_enabled", true);
        descriptor = x28Var;
    }

    private ProfileAppearance$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        yz5[] yz5VarArr = ProfileAppearance.$childSerializers;
        e5a e5aVar = e5a.a;
        return new KSerializer[]{e5aVar, e5aVar, yz5VarArr[2].getValue(), e5aVar, a51.a};
    }

    @Override // defpackage.o33
    public final ProfileAppearance deserialize(Decoder decoder) {
        List list;
        String str;
        String strDecodeStringElement;
        boolean zDecodeBooleanElement;
        int i;
        String str2;
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        yz5[] yz5VarArr = ProfileAppearance.$childSerializers;
        ProfileAppearance profileAppearance = null;
        if (ie2VarBeginStructure.decodeSequentially()) {
            String strDecodeStringElement2 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement3 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 1);
            list = (List) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 2, (o33) yz5VarArr[2].getValue(), null);
            str = strDecodeStringElement2;
            strDecodeStringElement = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 3);
            zDecodeBooleanElement = ie2VarBeginStructure.decodeBooleanElement(serialDescriptor, 4);
            i = 31;
            str2 = strDecodeStringElement3;
        } else {
            boolean z = true;
            boolean zDecodeBooleanElement2 = false;
            int i2 = 0;
            List list2 = null;
            String strDecodeStringElement4 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            while (z) {
                profileAppearance = profileAppearance;
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    strDecodeStringElement4 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 0);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    strDecodeStringElement6 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 1);
                    i2 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    list2 = (List) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 2, (o33) yz5VarArr[2].getValue(), list2);
                    i2 |= 4;
                } else if (iDecodeElementIndex == 3) {
                    strDecodeStringElement5 = ie2VarBeginStructure.decodeStringElement(serialDescriptor, 3);
                    i2 |= 8;
                } else {
                    if (iDecodeElementIndex != 4) {
                        l24.g(iDecodeElementIndex);
                        return profileAppearance;
                    }
                    zDecodeBooleanElement2 = ie2VarBeginStructure.decodeBooleanElement(serialDescriptor, 4);
                    i2 |= 16;
                }
            }
            list = list2;
            str = strDecodeStringElement4;
            strDecodeStringElement = strDecodeStringElement5;
            zDecodeBooleanElement = zDecodeBooleanElement2;
            i = i2;
            str2 = strDecodeStringElement6;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new ProfileAppearance(i, str, str2, list, strDecodeStringElement, zDecodeBooleanElement, (sf9) null);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, ProfileAppearance value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        ProfileAppearance.write$Self$KawaiiAnimesKMP_composeApp(value, je2VarBeginStructure, serialDescriptor);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }

    @Override // defpackage.yg4
    public /* bridge */ KSerializer[] typeParametersSerializers() {
        return rk3.M;
    }
}
