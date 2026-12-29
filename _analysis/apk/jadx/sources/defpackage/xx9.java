package defpackage;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xx9 {
    public final <T> KSerializer serializer(final KSerializer kSerializer) {
        kSerializer.getClass();
        return new yg4() { // from class: wx9
            private final SerialDescriptor descriptor;

            {
                x28 x28Var = new x28("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", this, 2);
                x28Var.b("keys", false);
                x28Var.b("values", false);
                this.descriptor = x28Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.yg4
            public final KSerializer[] childSerializers() {
                return new KSerializer[]{yx9.c[0].getValue(), new bj0(kSerializer, (byte) 0)};
            }

            @Override // defpackage.o33
            public final Object deserialize(Decoder decoder) {
                List list;
                List list2;
                int i;
                SerialDescriptor serialDescriptor = this.descriptor;
                ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
                yz5[] yz5VarArr = yx9.c;
                boolean zDecodeSequentially = ie2VarBeginStructure.decodeSequentially();
                KSerializer kSerializer2 = kSerializer;
                if (zDecodeSequentially) {
                    list2 = (List) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, (o33) yz5VarArr[0].getValue(), null);
                    list = (List) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 1, new bj0(kSerializer2, (byte) 0), null);
                    i = 3;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    List list3 = null;
                    List list4 = null;
                    while (z) {
                        int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                        if (iDecodeElementIndex == -1) {
                            z = false;
                        } else if (iDecodeElementIndex == 0) {
                            list4 = (List) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 0, (o33) yz5VarArr[0].getValue(), list4);
                            i2 |= 1;
                        } else {
                            if (iDecodeElementIndex != 1) {
                                l24.g(iDecodeElementIndex);
                                return null;
                            }
                            list3 = (List) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 1, new bj0(kSerializer2, (byte) 0), list3);
                            i2 |= 2;
                        }
                    }
                    list = list3;
                    list2 = list4;
                    i = i2;
                }
                ie2VarBeginStructure.endStructure(serialDescriptor);
                return new yx9(list2, i, list);
            }

            @Override // defpackage.yf9, defpackage.o33
            public final SerialDescriptor getDescriptor() {
                return this.descriptor;
            }

            @Override // defpackage.yf9
            public final void serialize(Encoder encoder, Object obj) {
                yx9 yx9Var = (yx9) obj;
                yx9Var.getClass();
                SerialDescriptor serialDescriptor = this.descriptor;
                je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
                je2VarBeginStructure.encodeSerializableElement(serialDescriptor, 0, (yf9) yx9.c[0].getValue(), yx9Var.a);
                je2VarBeginStructure.encodeSerializableElement(serialDescriptor, 1, new bj0(kSerializer, (byte) 0), yx9Var.b);
                je2VarBeginStructure.endStructure(serialDescriptor);
            }

            @Override // defpackage.yg4
            public final KSerializer[] typeParametersSerializers() {
                return new KSerializer[]{kSerializer};
            }
        };
    }
}
