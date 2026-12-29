package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p0 implements Decoder, ie2 {
    public static /* synthetic */ Object decodeSerializableValue$default(p0 p0Var, o33 o33Var, Object obj, int i, Object obj2) {
        if (obj2 != null) {
            rj6.u("Super calls with default arguments not supported in this target, function: decodeSerializableValue");
            return null;
        }
        if ((i & 2) != 0) {
            obj = null;
        }
        return p0Var.decodeSerializableValue(o33Var, obj);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public ie2 beginStructure(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean decodeBoolean() {
        Object objDecodeValue = decodeValue();
        objDecodeValue.getClass();
        return ((Boolean) objDecodeValue).booleanValue();
    }

    @Override // defpackage.ie2
    public final boolean decodeBooleanElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return decodeBoolean();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public byte decodeByte() {
        Object objDecodeValue = decodeValue();
        objDecodeValue.getClass();
        return ((Byte) objDecodeValue).byteValue();
    }

    @Override // defpackage.ie2
    public final byte decodeByteElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return decodeByte();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public char decodeChar() {
        Object objDecodeValue = decodeValue();
        objDecodeValue.getClass();
        return ((Character) objDecodeValue).charValue();
    }

    @Override // defpackage.ie2
    public final char decodeCharElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return decodeChar();
    }

    @Override // defpackage.ie2
    public int decodeCollectionSize(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return -1;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public double decodeDouble() {
        Object objDecodeValue = decodeValue();
        objDecodeValue.getClass();
        return ((Double) objDecodeValue).doubleValue();
    }

    @Override // defpackage.ie2
    public final double decodeDoubleElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return decodeDouble();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int decodeEnum(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        Object objDecodeValue = decodeValue();
        objDecodeValue.getClass();
        return ((Integer) objDecodeValue).intValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public float decodeFloat() {
        Object objDecodeValue = decodeValue();
        objDecodeValue.getClass();
        return ((Float) objDecodeValue).floatValue();
    }

    @Override // defpackage.ie2
    public final float decodeFloatElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return decodeFloat();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Decoder decodeInline(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // defpackage.ie2
    public Decoder decodeInlineElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return decodeInline(serialDescriptor.getElementDescriptor(i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int decodeInt() {
        Object objDecodeValue = decodeValue();
        objDecodeValue.getClass();
        return ((Integer) objDecodeValue).intValue();
    }

    @Override // defpackage.ie2
    public final int decodeIntElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return decodeInt();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public long decodeLong() {
        Object objDecodeValue = decodeValue();
        objDecodeValue.getClass();
        return ((Long) objDecodeValue).longValue();
    }

    @Override // defpackage.ie2
    public final long decodeLongElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return decodeLong();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean decodeNotNullMark() {
        return true;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Void decodeNull() {
        return null;
    }

    @Override // defpackage.ie2
    public final <T> T decodeNullableSerializableElement(SerialDescriptor serialDescriptor, int i, o33 o33Var, T t) {
        serialDescriptor.getClass();
        o33Var.getClass();
        return (o33Var.getDescriptor().isNullable() || decodeNotNullMark()) ? (T) decodeSerializableValue(o33Var, t) : (T) decodeNull();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public /* bridge */ <T> T decodeNullableSerializableValue(o33 o33Var) {
        return (T) super.decodeNullableSerializableValue(o33Var);
    }

    @Override // defpackage.ie2
    public /* bridge */ boolean decodeSequentially() {
        return false;
    }

    @Override // defpackage.ie2
    public <T> T decodeSerializableElement(SerialDescriptor serialDescriptor, int i, o33 o33Var, T t) {
        serialDescriptor.getClass();
        o33Var.getClass();
        return (T) decodeSerializableValue(o33Var, t);
    }

    public <T> T decodeSerializableValue(o33 o33Var, T t) {
        o33Var.getClass();
        return (T) decodeSerializableValue(o33Var);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public short decodeShort() {
        Object objDecodeValue = decodeValue();
        objDecodeValue.getClass();
        return ((Short) objDecodeValue).shortValue();
    }

    @Override // defpackage.ie2
    public final short decodeShortElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return decodeShort();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public String decodeString() {
        Object objDecodeValue = decodeValue();
        objDecodeValue.getClass();
        return (String) objDecodeValue;
    }

    @Override // defpackage.ie2
    public final String decodeStringElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return decodeString();
    }

    public Object decodeValue() {
        throw new tf9(pq8.a.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // defpackage.ie2
    public void endStructure(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public /* bridge */ <T> T decodeSerializableValue(o33 o33Var) {
        return (T) super.decodeSerializableValue(o33Var);
    }
}
