package kotlinx.serialization.encoding;

import defpackage.ie2;
import defpackage.o33;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public interface Decoder {
    ie2 beginStructure(SerialDescriptor serialDescriptor);

    boolean decodeBoolean();

    byte decodeByte();

    char decodeChar();

    double decodeDouble();

    int decodeEnum(SerialDescriptor serialDescriptor);

    float decodeFloat();

    Decoder decodeInline(SerialDescriptor serialDescriptor);

    int decodeInt();

    long decodeLong();

    boolean decodeNotNullMark();

    Void decodeNull();

    default Object decodeNullableSerializableValue(o33 o33Var) {
        o33Var.getClass();
        return (o33Var.getDescriptor().isNullable() || decodeNotNullMark()) ? decodeSerializableValue(o33Var) : decodeNull();
    }

    default Object decodeSerializableValue(o33 o33Var) {
        o33Var.getClass();
        return o33Var.deserialize(this);
    }

    short decodeShort();

    String decodeString();
}
