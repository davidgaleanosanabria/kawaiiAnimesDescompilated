package defpackage;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class c67 implements KSerializer {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public c67(KSerializer kSerializer, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                kSerializer.getClass();
                this.b = kSerializer;
                bj0 bj0Var = new bj0(kSerializer, (byte) 0);
                this.c = bj0Var;
                this.d = q61.b("androidx.compose.runtime.SnapshotStateList", (xi0) bj0Var.c);
                break;
            default:
                this.b = kSerializer;
                c67 c67Var = new c67(kSerializer, (byte) 2);
                this.c = c67Var;
                this.d = q61.b("androidx.navigation3.runtime.NavBackStack", (exb) c67Var.d);
                break;
        }
    }

    @Override // defpackage.o33
    public final Object deserialize(Decoder decoder) {
        int iDecodeElementIndex;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new b67((dw9) decoder.decodeSerializableValue((c67) obj));
            case 1:
                SerialDescriptor descriptor = getDescriptor();
                ie2 ie2VarBeginStructure = decoder.beginStructure(descriptor);
                if (!ie2VarBeginStructure.decodeSequentially() && (iDecodeElementIndex = ie2VarBeginStructure.decodeElementIndex(getDescriptor())) != -1) {
                    throw new tf9(dl4.g(iDecodeElementIndex, "Unexpected index "));
                }
                ie2VarBeginStructure.endStructure(descriptor);
                return this.b;
            default:
                List list = (List) decoder.decodeSerializableValue((bj0) obj);
                dw9 dw9Var = new dw9();
                dw9Var.addAll(e02.a1(list));
                return dw9Var;
        }
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                return (exb) obj;
            case 1:
                return (SerialDescriptor) ((yz5) obj).getValue();
            default:
                return (exb) obj;
        }
    }

    @Override // defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                encoder.encodeSerializableValue((c67) obj2, ((b67) obj).D);
                break;
            case 1:
                obj.getClass();
                encoder.beginStructure(getDescriptor()).endStructure(getDescriptor());
                break;
            default:
                dw9 dw9Var = (dw9) obj;
                dw9Var.getClass();
                encoder.encodeSerializableValue((bj0) obj2, dw9Var);
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c67(String str, Object obj, Annotation[] annotationArr) {
        this(obj, str);
        this.a = (byte) 1;
        obj.getClass();
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.c = listAsList;
    }

    public c67(Object obj, String str) {
        this.a = (byte) 1;
        obj.getClass();
        this.b = obj;
        this.c = im3.D;
        this.d = hib.D(e66.E, new b87(str, this, (byte) 2));
    }
}
