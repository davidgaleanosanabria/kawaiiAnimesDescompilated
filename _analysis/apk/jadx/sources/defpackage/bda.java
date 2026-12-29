package defpackage;

import java.util.ArrayList;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bda implements Encoder, je2 {
    private final ArrayList<Object> tagStack = new ArrayList<>();

    @Override // kotlinx.serialization.encoding.Encoder
    public /* bridge */ je2 beginCollection(SerialDescriptor serialDescriptor, int i) {
        return super.beginCollection(serialDescriptor, i);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeBoolean(boolean z) {
        encodeTaggedBoolean(popTag(), z);
    }

    @Override // defpackage.je2
    public final void encodeBooleanElement(SerialDescriptor serialDescriptor, int i, boolean z) {
        serialDescriptor.getClass();
        encodeTaggedBoolean(getTag(serialDescriptor, i), z);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeByte(byte b) {
        encodeTaggedByte(popTag(), b);
    }

    @Override // defpackage.je2
    public final void encodeByteElement(SerialDescriptor serialDescriptor, int i, byte b) {
        serialDescriptor.getClass();
        encodeTaggedByte(getTag(serialDescriptor, i), b);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeChar(char c) {
        encodeTaggedChar(popTag(), c);
    }

    @Override // defpackage.je2
    public final void encodeCharElement(SerialDescriptor serialDescriptor, int i, char c) {
        serialDescriptor.getClass();
        encodeTaggedChar(getTag(serialDescriptor, i), c);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeDouble(double d) {
        encodeTaggedDouble(popTag(), d);
    }

    @Override // defpackage.je2
    public final void encodeDoubleElement(SerialDescriptor serialDescriptor, int i, double d) {
        serialDescriptor.getClass();
        encodeTaggedDouble(getTag(serialDescriptor, i), d);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeEnum(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        encodeTaggedEnum(popTag(), serialDescriptor, i);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeFloat(float f) {
        encodeTaggedFloat(popTag(), f);
    }

    @Override // defpackage.je2
    public final void encodeFloatElement(SerialDescriptor serialDescriptor, int i, float f) {
        serialDescriptor.getClass();
        encodeTaggedFloat(getTag(serialDescriptor, i), f);
    }

    @Override // defpackage.je2
    public final Encoder encodeInlineElement(SerialDescriptor serialDescriptor, int i) {
        serialDescriptor.getClass();
        return encodeTaggedInline(getTag(serialDescriptor, i), serialDescriptor.getElementDescriptor(i));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeInt(int i) {
        encodeTaggedInt(popTag(), i);
    }

    @Override // defpackage.je2
    public final void encodeIntElement(SerialDescriptor serialDescriptor, int i, int i2) {
        serialDescriptor.getClass();
        encodeTaggedInt(getTag(serialDescriptor, i), i2);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeLong(long j) {
        encodeTaggedLong(popTag(), j);
    }

    @Override // defpackage.je2
    public final void encodeLongElement(SerialDescriptor serialDescriptor, int i, long j) {
        serialDescriptor.getClass();
        encodeTaggedLong(getTag(serialDescriptor, i), j);
    }

    @Override // defpackage.je2
    public <T> void encodeNullableSerializableElement(SerialDescriptor serialDescriptor, int i, yf9 yf9Var, T t) {
        serialDescriptor.getClass();
        yf9Var.getClass();
        pushTag(getTag(serialDescriptor, i));
        encodeNullableSerializableValue(yf9Var, t);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public /* bridge */ <T> void encodeNullableSerializableValue(yf9 yf9Var, T t) {
        super.encodeNullableSerializableValue(yf9Var, t);
    }

    @Override // defpackage.je2
    public <T> void encodeSerializableElement(SerialDescriptor serialDescriptor, int i, yf9 yf9Var, T t) {
        serialDescriptor.getClass();
        yf9Var.getClass();
        pushTag(getTag(serialDescriptor, i));
        encodeSerializableValue(yf9Var, t);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract /* bridge */ void encodeSerializableValue(yf9 yf9Var, Object obj);

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeShort(short s) {
        encodeTaggedShort(popTag(), s);
    }

    @Override // defpackage.je2
    public final void encodeShortElement(SerialDescriptor serialDescriptor, int i, short s) {
        serialDescriptor.getClass();
        encodeTaggedShort(getTag(serialDescriptor, i), s);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeString(String str) {
        str.getClass();
        encodeTaggedString(popTag(), str);
    }

    @Override // defpackage.je2
    public final void encodeStringElement(SerialDescriptor serialDescriptor, int i, String str) {
        serialDescriptor.getClass();
        str.getClass();
        encodeTaggedString(getTag(serialDescriptor, i), str);
    }

    public abstract void encodeTaggedBoolean(Object obj, boolean z);

    public abstract void encodeTaggedByte(Object obj, byte b);

    public abstract void encodeTaggedChar(Object obj, char c);

    public abstract void encodeTaggedDouble(Object obj, double d);

    public abstract void encodeTaggedEnum(Object obj, SerialDescriptor serialDescriptor, int i);

    public abstract void encodeTaggedFloat(Object obj, float f);

    public abstract Encoder encodeTaggedInline(Object obj, SerialDescriptor serialDescriptor);

    public abstract void encodeTaggedInt(Object obj, int i);

    public abstract void encodeTaggedLong(Object obj, long j);

    public abstract void encodeTaggedShort(Object obj, short s);

    public abstract void encodeTaggedString(Object obj, String str);

    public abstract void endEncode(SerialDescriptor serialDescriptor);

    @Override // defpackage.je2
    public final void endStructure(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (!this.tagStack.isEmpty()) {
            popTag();
        }
        endEncode(serialDescriptor);
    }

    public final Object getCurrentTag() {
        return e02.B0(this.tagStack);
    }

    public final Object getCurrentTagOrNull() {
        return e02.C0(this.tagStack);
    }

    public abstract Object getTag(SerialDescriptor serialDescriptor, int i);

    public final Object popTag() {
        if (this.tagStack.isEmpty()) {
            throw new tf9("No tag in stack for requested element");
        }
        ArrayList<Object> arrayList = this.tagStack;
        return arrayList.remove(vec.A(arrayList));
    }

    public final void pushTag(Object obj) {
        this.tagStack.add(obj);
    }

    public void encodeTaggedNonNullMark(Object obj) {
    }
}
