package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ch5 {
    private boolean isUnmarkedNull;
    private final wk3 origin;

    public ch5(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        this.origin = new wk3(serialDescriptor, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean readIfAbsent(SerialDescriptor serialDescriptor, int i) {
        boolean z = !serialDescriptor.isElementOptional(i) && serialDescriptor.getElementDescriptor(i).isNullable();
        this.isUnmarkedNull = z;
        return z;
    }

    public final boolean isUnmarkedNull$org_jetbrains_kotlinx_kotlinx_serialization_json() {
        return this.isUnmarkedNull;
    }

    public final void mark$org_jetbrains_kotlinx_kotlinx_serialization_json(int i) {
        wk3 wk3Var = this.origin;
        if (i < 64) {
            wk3Var.c |= 1 << i;
            return;
        }
        int i2 = (i >>> 6) - 1;
        long[] jArr = wk3Var.d;
        jArr[i2] = jArr[i2] | (1 << (i & 63));
    }

    public final int nextUnmarkedIndex$org_jetbrains_kotlinx_kotlinx_serialization_json() {
        int iNumberOfTrailingZeros;
        wk3 wk3Var = this.origin;
        a aVar = wk3Var.b;
        SerialDescriptor serialDescriptor = wk3Var.a;
        int elementsCount = serialDescriptor.getElementsCount();
        do {
            long j = wk3Var.c;
            if (j == -1) {
                if (elementsCount <= 64) {
                    return -1;
                }
                long[] jArr = wk3Var.d;
                int length = jArr.length;
                int i = 0;
                while (i < length) {
                    int i2 = i + 1;
                    int i3 = i2 << 6;
                    long j2 = jArr[i];
                    while (j2 != -1) {
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j2);
                        j2 |= 1 << iNumberOfTrailingZeros2;
                        int i4 = iNumberOfTrailingZeros2 + i3;
                        if (((Boolean) aVar.invoke(serialDescriptor, Integer.valueOf(i4))).booleanValue()) {
                            jArr[i] = j2;
                            return i4;
                        }
                    }
                    jArr[i] = j2;
                    i = i2;
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
            wk3Var.c |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) aVar.invoke(serialDescriptor, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    public static final /* synthetic */ class a extends df4 implements ge4 {
        public a(Object obj) {
            super(2, obj, ch5.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        public final Boolean invoke(SerialDescriptor serialDescriptor, int i) {
            serialDescriptor.getClass();
            return Boolean.valueOf(((ch5) this.receiver).readIfAbsent(serialDescriptor, i));
        }

        @Override // defpackage.ge4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((SerialDescriptor) obj, ((Number) obj2).intValue());
        }
    }
}
