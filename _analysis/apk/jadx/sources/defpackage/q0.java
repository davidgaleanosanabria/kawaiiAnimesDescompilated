package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q0 implements Encoder, je2 {
    @Override // kotlinx.serialization.encoding.Encoder
    public /* bridge */ je2 beginCollection(SerialDescriptor serialDescriptor, int i) {
        return super.beginCollection(serialDescriptor, i);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public je2 beginStructure(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeBoolean(boolean z) {
        encodeValue(Boolean.valueOf(z));
    }

    @Override // defpackage.je2
    public final void encodeBooleanElement(SerialDescriptor serialDescriptor, int i, boolean z) {
        serialDescriptor.getClass();
        if (encodeElement(serialDescriptor, i)) {
            encodeBoolean(z);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeByte(byte b) {
        encodeValue(Byte.valueOf(b));
    }

    @Override // defpackage.je2
    public final void encodeByteElement(SerialDescriptor serialDescriptor, int i, byte b) {
        serialDescriptor.getClass();
        if (encodeElement(serialDescriptor, i)) {
            encodeByte(b);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeChar(char c) {
        encodeValue(Character.valueOf(c));
    }

    @Override // defpackage.je2
    public final void encodeCharElement(SerialDescriptor serialDescriptor, int i, char c) {
        serialDescriptor.getClass();
        if (encodeElement(serialDescriptor, i)) {
            encodeChar(c);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeDouble(double d) {
        encodeValue(Double.valueOf(d));
    }

    @Override // defpackage.je2
    public final void encodeDoubleElement(SerialDescriptor serialDescriptor, int i, double d) {
        serialDescriptor.getClass();
        if (encodeElement(serialDescriptor, i)) {
            encodeDouble(d);
        }
    }

    public boolean encodeElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return true;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeEnum(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        encodeValue(Integer.valueOf(i));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeFloat(float f) {
        encodeValue(Float.valueOf(f));
    }

    @Override // defpackage.je2
    public final void encodeFloatElement(SerialDescriptor serialDescriptor, int i, float f) {
        serialDescriptor.getClass();
        if (encodeElement(serialDescriptor, i)) {
            encodeFloat(f);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public Encoder encodeInline(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // defpackage.je2
    public final Encoder encodeInlineElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return encodeElement(serialDescriptor, i) ? encodeInline(serialDescriptor.getElementDescriptor(i)) : xb7.a;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeInt(int i) {
        encodeValue(Integer.valueOf(i));
    }

    @Override // defpackage.je2
    public final void encodeIntElement(SerialDescriptor serialDescriptor, int i, int i2) {
        serialDescriptor.getClass();
        if (encodeElement(serialDescriptor, i)) {
            encodeInt(i2);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeLong(long j) {
        encodeValue(Long.valueOf(j));
    }

    @Override // defpackage.je2
    public final void encodeLongElement(SerialDescriptor serialDescriptor, int i, long j) {
        serialDescriptor.getClass();
        if (encodeElement(serialDescriptor, i)) {
            encodeLong(j);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeNull() {
        throw new tf9("'null' is not supported by default");
    }

    @Override // defpackage.je2
    public <T> void encodeNullableSerializableElement(SerialDescriptor serialDescriptor, int i, yf9 yf9Var, T t) {
        serialDescriptor.getClass();
        yf9Var.getClass();
        if (encodeElement(serialDescriptor, i)) {
            encodeNullableSerializableValue(yf9Var, t);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public /* bridge */ <T> void encodeNullableSerializableValue(yf9 yf9Var, T t) {
        super.encodeNullableSerializableValue(yf9Var, t);
    }

    @Override // defpackage.je2
    public <T> void encodeSerializableElement(SerialDescriptor serialDescriptor, int i, yf9 yf9Var, T t) {
        serialDescriptor.getClass();
        yf9Var.getClass();
        if (encodeElement(serialDescriptor, i)) {
            encodeSerializableValue(yf9Var, t);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public /* bridge */ <T> void encodeSerializableValue(yf9 yf9Var, T t) {
        super.encodeSerializableValue(yf9Var, t);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeShort(short s) {
        encodeValue(Short.valueOf(s));
    }

    @Override // defpackage.je2
    public final void encodeShortElement(SerialDescriptor serialDescriptor, int i, short s) {
        serialDescriptor.getClass();
        if (encodeElement(serialDescriptor, i)) {
            encodeShort(s);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void encodeString(String str) {
        str.getClass();
        encodeValue(str);
    }

    @Override // defpackage.je2
    public final void encodeStringElement(SerialDescriptor serialDescriptor, int i, String str) {
        serialDescriptor.getClass();
        str.getClass();
        if (encodeElement(serialDescriptor, i)) {
            encodeString(str);
        }
    }

    public void encodeValue(Object obj) {
        obj.getClass();
        StringBuilder sb = new StringBuilder("Non-serializable ");
        Class<?> cls = obj.getClass();
        qq8 qq8Var = pq8.a;
        sb.append(qq8Var.b(cls));
        sb.append(" is not supported by ");
        sb.append(qq8Var.b(getClass()));
        sb.append(" encoder");
        throw new tf9(sb.toString());
    }

    @Override // defpackage.je2
    public void endStructure(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    @Override // defpackage.je2
    public boolean shouldEncodeElementDefault(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return true;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public /* bridge */ void encodeNotNullMark() {
    }
}
