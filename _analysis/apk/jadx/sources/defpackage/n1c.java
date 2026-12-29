package defpackage;

import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class n1c extends Fragment {
    public final qo6 D = new qo6((byte) 24);

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.D.E).values().iterator();
        while (it.hasNext()) {
            ((hzb) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.D.E).values().iterator();
        if (it.hasNext()) {
            ((hzb) it.next()).getClass();
            throw null;
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        for (Map.Entry entry : ((Map) this.D.E).entrySet()) {
            ((hzb) entry.getValue()).b(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        qo6 qo6Var = this.D;
        qo6Var.getClass();
        Iterator it = ((Map) qo6Var.E).values().iterator();
        while (it.hasNext()) {
            ((hzb) it.next()).getClass();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        qo6 qo6Var = this.D;
        qo6Var.getClass();
        Iterator it = ((Map) qo6Var.E).values().iterator();
        while (it.hasNext()) {
            ((hzb) it.next()).e();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        qo6 qo6Var = this.D;
        if (bundle == null) {
            qo6Var.getClass();
            return;
        }
        Iterator it = ((Map) qo6Var.E).entrySet().iterator();
        if (it.hasNext()) {
            ((hzb) ((Map.Entry) it.next()).getValue()).getClass();
            throw null;
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        qo6 qo6Var = this.D;
        qo6Var.getClass();
        for (hzb hzbVar : ((Map) qo6Var.E).values()) {
            hzbVar.D = true;
            hzbVar.e();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        qo6 qo6Var = this.D;
        qo6Var.getClass();
        Iterator it = ((Map) qo6Var.E).values().iterator();
        while (it.hasNext()) {
            ((hzb) it.next()).c();
        }
    }
}
