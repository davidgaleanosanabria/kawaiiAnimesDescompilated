package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class of4 implements yg4 {
    public static final of4 a;
    private static final SerialDescriptor descriptor;

    static {
        of4 of4Var = new of4();
        a = of4Var;
        x28 x28Var = new x28("io.ktor.util.date.GMTDate", of4Var, 9);
        x28Var.b("seconds", false);
        x28Var.b("minutes", false);
        x28Var.b("hours", false);
        x28Var.b("dayOfWeek", false);
        x28Var.b("dayOfMonth", false);
        x28Var.b("dayOfYear", false);
        x28Var.b("month", false);
        x28Var.b("year", false);
        x28Var.b("timestamp", false);
        descriptor = x28Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yg4
    public final KSerializer[] childSerializers() {
        yz5[] yz5VarArr = qf4.M;
        ka5 ka5Var = ka5.a;
        return new KSerializer[]{ka5Var, ka5Var, ka5Var, yz5VarArr[3].getValue(), ka5Var, ka5Var, yz5VarArr[6].getValue(), ka5Var, bi6.a};
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        wx6 wx6Var;
        trb trbVar;
        int i;
        int i2;
        int iDecodeIntElement;
        int i3;
        int i4;
        int i5;
        int i6;
        long jDecodeLongElement;
        SerialDescriptor serialDescriptor = descriptor;
        ie2 ie2VarBeginStructure = decoder.beginStructure(serialDescriptor);
        yz5[] yz5VarArr = qf4.M;
        int i7 = 7;
        if (ie2VarBeginStructure.decodeSequentially()) {
            int iDecodeIntElement2 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 0);
            int iDecodeIntElement3 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 1);
            int iDecodeIntElement4 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 2);
            trb trbVar2 = (trb) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 3, (o33) yz5VarArr[3].getValue(), null);
            int iDecodeIntElement5 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 4);
            int iDecodeIntElement6 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 5);
            wx6Var = (wx6) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 6, (o33) yz5VarArr[6].getValue(), null);
            i2 = iDecodeIntElement2;
            iDecodeIntElement = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 7);
            i3 = iDecodeIntElement6;
            i = 511;
            i4 = iDecodeIntElement5;
            i5 = iDecodeIntElement4;
            trbVar = trbVar2;
            i6 = iDecodeIntElement3;
            jDecodeLongElement = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 8);
        } else {
            boolean z = true;
            int iDecodeIntElement7 = 0;
            int iDecodeIntElement8 = 0;
            int iDecodeIntElement9 = 0;
            int iDecodeIntElement10 = 0;
            wx6 wx6Var2 = null;
            long jDecodeLongElement2 = 0;
            int i8 = 0;
            int iDecodeIntElement11 = 0;
            int iDecodeIntElement12 = 0;
            trb trbVar3 = null;
            while (z) {
                int iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        iDecodeIntElement11 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 0);
                        i8 |= 1;
                        break;
                    case 1:
                        iDecodeIntElement10 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 1);
                        i8 |= 2;
                        break;
                    case 2:
                        iDecodeIntElement9 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 2);
                        i8 |= 4;
                        break;
                    case 3:
                        trbVar3 = (trb) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 3, (o33) yz5VarArr[3].getValue(), trbVar3);
                        i8 |= 8;
                        break;
                    case 4:
                        iDecodeIntElement8 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 4);
                        i8 |= 16;
                        break;
                    case 5:
                        iDecodeIntElement7 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, 5);
                        i8 |= 32;
                        break;
                    case 6:
                        wx6Var2 = (wx6) ie2VarBeginStructure.decodeSerializableElement(serialDescriptor, 6, (o33) yz5VarArr[6].getValue(), wx6Var2);
                        i8 |= 64;
                        break;
                    case 7:
                        iDecodeIntElement12 = ie2VarBeginStructure.decodeIntElement(serialDescriptor, i7);
                        i8 |= 128;
                        continue;
                    case 8:
                        jDecodeLongElement2 = ie2VarBeginStructure.decodeLongElement(serialDescriptor, 8);
                        i8 |= 256;
                        continue;
                    default:
                        l24.g(iDecodeElementIndex);
                        return null;
                }
                i7 = 7;
            }
            wx6Var = wx6Var2;
            trbVar = trbVar3;
            i = i8;
            i2 = iDecodeIntElement11;
            iDecodeIntElement = iDecodeIntElement12;
            i3 = iDecodeIntElement7;
            i4 = iDecodeIntElement8;
            i5 = iDecodeIntElement9;
            i6 = iDecodeIntElement10;
            jDecodeLongElement = jDecodeLongElement2;
        }
        ie2VarBeginStructure.endStructure(serialDescriptor);
        return new qf4(i, i2, i6, i5, trbVar, i4, i3, wx6Var, iDecodeIntElement, jDecodeLongElement);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        qf4 qf4Var = (qf4) obj;
        qf4Var.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        je2 je2VarBeginStructure = encoder.beginStructure(serialDescriptor);
        yz5[] yz5VarArr = qf4.M;
        je2VarBeginStructure.encodeIntElement(serialDescriptor, 0, qf4Var.D);
        je2VarBeginStructure.encodeIntElement(serialDescriptor, 1, qf4Var.E);
        je2VarBeginStructure.encodeIntElement(serialDescriptor, 2, qf4Var.F);
        je2VarBeginStructure.encodeSerializableElement(serialDescriptor, 3, (yf9) yz5VarArr[3].getValue(), qf4Var.G);
        je2VarBeginStructure.encodeIntElement(serialDescriptor, 4, qf4Var.H);
        je2VarBeginStructure.encodeIntElement(serialDescriptor, 5, qf4Var.I);
        je2VarBeginStructure.encodeSerializableElement(serialDescriptor, 6, (yf9) yz5VarArr[6].getValue(), qf4Var.J);
        je2VarBeginStructure.encodeIntElement(serialDescriptor, 7, qf4Var.K);
        je2VarBeginStructure.encodeLongElement(serialDescriptor, 8, qf4Var.L);
        je2VarBeginStructure.endStructure(serialDescriptor);
    }
}
