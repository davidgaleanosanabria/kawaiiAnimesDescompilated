package defpackage;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class w16 extends a2 {
    public MotionEvent D;
    public final int E;
    public ArrayList F;

    public w16(MotionEvent motionEvent, int i) {
        this.D = motionEvent;
        this.E = i;
    }

    @Override // defpackage.g0, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof bp4) {
            return super.contains((bp4) obj);
        }
        return false;
    }

    @Override // defpackage.g0
    public final int e() {
        return ((ArrayList) f()).size();
    }

    public final List f() {
        ArrayList arrayList = this.F;
        if (arrayList != null) {
            return arrayList;
        }
        MotionEvent motionEvent = this.D;
        motionEvent.getClass();
        int historySize = motionEvent.getHistorySize();
        ArrayList arrayList2 = new ArrayList(historySize);
        for (int i = 0; i < historySize; i++) {
            int i2 = this.E;
            float historicalX = motionEvent.getHistoricalX(i2, i);
            float historicalY = motionEvent.getHistoricalY(i2, i);
            if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) < 2139095040) {
                arrayList2.add(new bp4(motionEvent.getHistoricalEventTime(i), (((long) Float.floatToRawIntBits(historicalX)) << 32) | (((long) Float.floatToRawIntBits(historicalY)) & 4294967295L), 1.0f, 0L));
            }
        }
        this.F = arrayList2;
        this.D = null;
        return arrayList2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (bp4) ((ArrayList) f()).get(i);
    }

    @Override // defpackage.a2, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof bp4) {
            return super.indexOf((bp4) obj);
        }
        return -1;
    }

    @Override // defpackage.a2, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof bp4) {
            return super.lastIndexOf((bp4) obj);
        }
        return -1;
    }
}
