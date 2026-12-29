package defpackage;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d02 extends h0 {
    public final KSerializer a;

    public d02(KSerializer kSerializer) {
        this.a = kSerializer;
    }

    @Override // defpackage.h0
    public final void f(ie2 ie2Var, Object obj, int i, int i2) {
        if (i2 < 0) {
            fi3.j("Size must be known in advance when using READ_ALL");
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            g(ie2Var, i + i3, obj);
        }
    }

    @Override // defpackage.h0
    public void g(ie2 ie2Var, int i, Object obj) {
        i(i, obj, ie2Var.decodeSerializableElement(getDescriptor(), i, this.a, null));
    }

    public void i(int i, Object obj, Object obj2) {
        ((j88) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // defpackage.yf9
    public void serialize(Encoder encoder, Object obj) {
        int iD = d(obj);
        SerialDescriptor descriptor = getDescriptor();
        je2 je2VarBeginCollection = encoder.beginCollection(descriptor, iD);
        Iterator itC = c(obj);
        for (int i = 0; i < iD; i++) {
            je2VarBeginCollection.encodeSerializableElement(getDescriptor(), i, this.a, itC.next());
        }
        je2VarBeginCollection.endStructure(descriptor);
    }
}
