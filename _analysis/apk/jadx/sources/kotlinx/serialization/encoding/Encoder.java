package kotlinx.serialization.encoding;

import defpackage.eg9;
import defpackage.je2;
import defpackage.yf9;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public interface Encoder {
    default je2 beginCollection(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return beginStructure(serialDescriptor);
    }

    je2 beginStructure(SerialDescriptor serialDescriptor);

    void encodeBoolean(boolean z);

    void encodeByte(byte b);

    void encodeChar(char c);

    void encodeDouble(double d);

    void encodeEnum(SerialDescriptor serialDescriptor, int i);

    void encodeFloat(float f);

    Encoder encodeInline(SerialDescriptor serialDescriptor);

    void encodeInt(int i);

    void encodeLong(long j);

    void encodeNull();

    default void encodeNullableSerializableValue(yf9 yf9Var, Object obj) {
        yf9Var.getClass();
        if (yf9Var.getDescriptor().isNullable()) {
            encodeSerializableValue(yf9Var, obj);
        } else if (obj == null) {
            encodeNull();
        } else {
            encodeNotNullMark();
            encodeSerializableValue(yf9Var, obj);
        }
    }

    default void encodeSerializableValue(yf9 yf9Var, Object obj) {
        yf9Var.getClass();
        yf9Var.serialize(this, obj);
    }

    void encodeShort(short s);

    void encodeString(String str);

    eg9 getSerializersModule();

    default void encodeNotNullMark() {
    }
}
