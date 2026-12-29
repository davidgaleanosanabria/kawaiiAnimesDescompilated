package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nfc implements Callable {
    public static final /* synthetic */ nfc b = new nfc(0);
    public static final /* synthetic */ nfc c = new nfc(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ nfc(byte b2) {
        this.a = b2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                epc epcVar = new epc("internal.platform", (byte) 4);
                epcVar.E.put("getVersion", new epc("getVersion", (byte) 3));
                return epcVar;
            default:
                return null;
        }
    }
}
