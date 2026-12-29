package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qp8 extends up8 implements pf5 {
    public final Constructor M;

    public qp8(Constructor constructor) {
        super((byte) 19);
        this.M = constructor;
    }

    @Override // defpackage.up8
    public final Member f0() {
        return this.M;
    }

    @Override // defpackage.pf5
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.M.getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new aq8(typeVariable));
        }
        return arrayList;
    }
}
