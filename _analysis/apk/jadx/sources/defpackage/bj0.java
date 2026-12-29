package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class bj0 extends d02 {
    public final /* synthetic */ byte b;
    public final db6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj0(KSerializer kSerializer, byte b) {
        super(kSerializer);
        this.b = b;
        kSerializer.getClass();
        switch (b) {
            case 1:
                super(kSerializer);
                SerialDescriptor descriptor = kSerializer.getDescriptor();
                descriptor.getClass();
                this.c = new xi0(descriptor, (byte) 2);
                break;
            case 2:
                super(kSerializer);
                SerialDescriptor descriptor2 = kSerializer.getDescriptor();
                descriptor2.getClass();
                this.c = new xi0(descriptor2, (byte) 3);
                break;
            default:
                SerialDescriptor descriptor3 = kSerializer.getDescriptor();
                descriptor3.getClass();
                this.c = new xi0(descriptor3, (byte) 1);
                break;
        }
    }

    @Override // defpackage.h0
    public final Object a(int i) {
        switch (this.b) {
            case 0:
                return i == -1 ? new ArrayList() : new ArrayList(i);
            case 1:
                return i == -1 ? new HashSet() : new HashSet((int) Math.ceil(i / 0.75f));
            default:
                return i == -1 ? new LinkedHashSet() : new LinkedHashSet((int) Math.ceil(i / 0.75f));
        }
    }

    @Override // defpackage.h0
    public final int b(Object obj) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList.size();
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet.size();
        }
    }

    @Override // defpackage.yf9, defpackage.o33
    public final SerialDescriptor getDescriptor() {
        byte b = this.b;
        db6 db6Var = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return (xi0) db6Var;
    }

    @Override // defpackage.h0
    public final Object h(Object obj) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet;
        }
    }

    @Override // defpackage.d02
    public final void i(int i, Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                arrayList.add(i, obj2);
                break;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                hashSet.add(obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                linkedHashSet.add(obj2);
                break;
        }
    }
}
