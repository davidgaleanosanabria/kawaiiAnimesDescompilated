package defpackage;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l88 extends d02 {
    public final k88 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l88(KSerializer kSerializer) {
        super(kSerializer);
        kSerializer.getClass();
        this.b = new k88(kSerializer.getDescriptor());
    }

    @Override // defpackage.h0
    public final Object a(int i) {
        return i == -1 ? k() : j(i);
    }

    @Override // defpackage.h0
    public final Iterator c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // defpackage.h0, defpackage.o33
    public final Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        return this.b;
    }

    public j88 j(int i) {
        return new t41(0, new boolean[i]);
    }

    public j88 k() {
        return new t41(0, new boolean[10]);
    }

    public void l(je2 je2Var, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        je2Var.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            je2Var.encodeBooleanElement(this.b, i2, zArr[i2]);
        }
    }

    @Override // defpackage.d02, defpackage.yf9
    public final void serialize(Encoder encoder, Object obj) {
        int iD = d(obj);
        k88 k88Var = this.b;
        je2 je2VarBeginCollection = encoder.beginCollection(k88Var, iD);
        l(je2VarBeginCollection, obj, iD);
        je2VarBeginCollection.endStructure(k88Var);
    }
}
