package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class t63 extends IOException {
    public final String D;

    public t63(FileNotFoundException fileNotFoundException) {
        super(fileNotFoundException);
        this.D = dl4.n("Encountered a [", fileNotFoundException.getMessage(), "]. If you are trying to use DataStore during direct boot, this exception likely indicates that your DataStore file is not located in the Device Encrypted Storage and therefore is not available for write access during direct boot mode. DataStore to be used during direct boot must be initialized using `DataStoreFactory.createInDeviceProtectedStorage()`.");
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.D;
    }
}
