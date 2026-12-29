package defpackage;

import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class db6 implements SerialDescriptor {
    public final SerialDescriptor a;

    public db6(SerialDescriptor serialDescriptor) {
        this.a = serialDescriptor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db6)) {
            return false;
        }
        db6 db6Var = (db6) obj;
        return vc5.c(this.a, db6Var.a) && vc5.c(getSerialName(), db6Var.getSerialName());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getElementAnnotations(int i) {
        c6c.K(i, getSerialName());
        return im3.D;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor getElementDescriptor(int i) {
        c6c.K(i, getSerialName());
        return this.a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int getElementIndex(String str) {
        str.getClass();
        Integer numD0 = y5a.D0(10, str);
        if (numD0 == null) {
            return -3;
        }
        if (numD0.intValue() < 0) {
            numD0 = null;
        }
        if (numD0 != null) {
            return numD0.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String getElementName(int i) {
        c6c.K(i, getSerialName());
        return String.valueOf(i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int getElementsCount() {
        return 1;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final mf9 getKind() {
        return l6a.b;
    }

    public final int hashCode() {
        return getSerialName().hashCode() + (this.a.hashCode() * 31);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean isElementOptional(int i) {
        c6c.K(i, getSerialName());
        return false;
    }

    public final String toString() {
        return getSerialName() + '(' + this.a + ')';
    }
}
