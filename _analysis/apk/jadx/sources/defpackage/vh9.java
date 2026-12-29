package defpackage;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vh9 implements yg4 {
    public static final vh9 a;
    private static final SerialDescriptor descriptor;

    static {
        vh9 vh9Var = new vh9();
        a = vh9Var;
        x28 x28Var = new x28("com.google.firebase.sessions.SessionData", vh9Var, 3);
        x28Var.b("sessionDetails", false);
        x28Var.b("backgroundTime", true);
        x28Var.b("processDataMap", true);
        descriptor = x28Var;
    }

    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{zh9.a, sm2.s(dna.a), sm2.s((KSerializer) xh9.d[2].getValue())};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        Map map;
        bi9 bi9Var;
        int i;
        fna fnaVar;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        yz5[] yz5VarArr = xh9.d;
        if (ie2VarBeginStructure.decodeSequentially()) {
            bi9Var = (bi9) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, zh9.a, null);
            fnaVar = (fna) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, dna.a, null);
            map = (Map) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (o33) yz5VarArr[2].getValue(), null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            Map map2 = null;
            bi9 bi9Var2 = null;
            fna fnaVar2 = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    bi9Var2 = (bi9) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, zh9.a, bi9Var2);
                    i2 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    fnaVar2 = (fna) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, dna.a, fnaVar2);
                    i2 |= 2;
                } else {
                    if (iDecodeElementIndex != 2) {
                        l24.g(iDecodeElementIndex);
                        return null;
                    }
                    map2 = (Map) ie2VarBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (o33) yz5VarArr[2].getValue(), map2);
                    i2 |= 4;
                }
            }
            map = map2;
            bi9Var = bi9Var2;
            i = i2;
            fnaVar = fnaVar2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new xh9(i, bi9Var, fnaVar, map);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        xh9 xh9Var = (xh9) obj;
        xh9Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        yz5[] yz5VarArr = xh9.d;
        zh9 zh9Var = zh9.a;
        bi9 bi9Var = xh9Var.a;
        Map map = xh9Var.c;
        fna fnaVar = xh9Var.b;
        je2VarBeginStructure.encodeSerializableElement(serialDescriptor, 0, zh9Var, bi9Var);
        if (je2VarBeginStructure.shouldEncodeElementDefault(serialDescriptor, 1) || fnaVar != null) {
            je2VarBeginStructure.encodeNullableSerializableElement(serialDescriptor, 1, dna.a, fnaVar);
        }
        if (je2VarBeginStructure.shouldEncodeElementDefault(serialDescriptor, 2) || map != null) {
            je2VarBeginStructure.encodeNullableSerializableElement(serialDescriptor, 2, (yf9) yz5VarArr[2].getValue(), map);
        }
        je2VarBeginStructure.endStructure(serialDescriptor);
    }
}
