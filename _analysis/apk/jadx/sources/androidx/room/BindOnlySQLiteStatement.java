package androidx.room;

import defpackage.k29;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u0005\b\u0002\u0018\u0000 ;2\u00020\u0001:\u0001;B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010\u001fJ\"\u0010\"\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\"\u0010#J\"\u0010$\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b$\u0010%J\"\u0010'\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020&H\u0096\u0001¢\u0006\u0004\b'\u0010(J\"\u0010)\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b)\u0010*J\"\u0010+\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b+\u0010,J\"\u0010-\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b-\u0010.J\"\u0010/\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u00020\u001d2\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b1\u00102J\u001a\u00103\u001a\u00020&2\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b3\u00104J\u001a\u00105\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b5\u0010\u001aJ\u001a\u00106\u001a\u00020\u00132\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b6\u0010\u0015J\u0016\u00108\u001a\b\u0012\u0004\u0012\u00020\u001007H\u0096\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u001dH\u0096\u0001¢\u0006\u0004\b:\u0010\u001f¨\u0006<"}, d2 = {"Landroidx/room/BindOnlySQLiteStatement;", "Lk29;", "delegate", "<init>", "(Lk29;)V", "", "index", "", "getBlob", "(I)[B", "", "getDouble", "(I)D", "", "getLong", "(I)J", "", "getText", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "getColumnType", "(I)I", "step", "()Z", "Loab;", "reset", "()V", "close", "value", "bindBlob", "(I[B)V", "bindDouble", "(ID)V", "", "bindFloat", "(IF)V", "bindLong", "(IJ)V", "bindInt", "(II)V", "bindBoolean", "(IZ)V", "bindText", "(ILjava/lang/String;)V", "bindNull", "(I)V", "getFloat", "(I)F", "getInt", "getBoolean", "", "getColumnNames", "()Ljava/util/List;", "clearBindings", "Companion", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class BindOnlySQLiteStatement implements k29 {
    private static final String ONLY_BIND_CALLS_ALLOWED_ERROR = "Only bind*() calls are allowed on the RoomRawQuery received statement.";
    private final /* synthetic */ k29 $$delegate_0;

    public BindOnlySQLiteStatement(k29 k29Var) {
        k29Var.getClass();
        this.$$delegate_0 = k29Var;
    }

    @Override // defpackage.k29
    /* JADX INFO: renamed from: bindBlob */
    public void mo17bindBlob(int index, byte[] value) {
        value.getClass();
        this.$$delegate_0.mo17bindBlob(index, value);
    }

    @Override // defpackage.k29
    public void bindBoolean(int index, boolean value) {
        this.$$delegate_0.bindBoolean(index, value);
    }

    @Override // defpackage.k29
    /* JADX INFO: renamed from: bindDouble */
    public void mo18bindDouble(int index, double value) {
        this.$$delegate_0.mo18bindDouble(index, value);
    }

    @Override // defpackage.k29
    public void bindFloat(int index, float value) {
        this.$$delegate_0.bindFloat(index, value);
    }

    @Override // defpackage.k29
    public void bindInt(int index, int value) {
        this.$$delegate_0.bindInt(index, value);
    }

    @Override // defpackage.k29
    /* JADX INFO: renamed from: bindLong */
    public void mo19bindLong(int index, long value) {
        this.$$delegate_0.mo19bindLong(index, value);
    }

    @Override // defpackage.k29
    /* JADX INFO: renamed from: bindNull */
    public void mo20bindNull(int index) {
        this.$$delegate_0.mo20bindNull(index);
    }

    @Override // defpackage.k29
    /* JADX INFO: renamed from: bindText */
    public void mo21bindText(int index, String value) {
        value.getClass();
        this.$$delegate_0.mo21bindText(index, value);
    }

    @Override // defpackage.k29
    /* JADX INFO: renamed from: clearBindings */
    public void mo22clearBindings() {
        this.$$delegate_0.mo22clearBindings();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException(ONLY_BIND_CALLS_ALLOWED_ERROR);
    }

    @Override // defpackage.k29
    public byte[] getBlob(int index) {
        throw new IllegalStateException(ONLY_BIND_CALLS_ALLOWED_ERROR);
    }

    @Override // defpackage.k29
    public boolean getBoolean(int index) {
        return this.$$delegate_0.getBoolean(index);
    }

    @Override // defpackage.k29
    public int getColumnCount() {
        throw new IllegalStateException(ONLY_BIND_CALLS_ALLOWED_ERROR);
    }

    @Override // defpackage.k29
    public String getColumnName(int index) {
        throw new IllegalStateException(ONLY_BIND_CALLS_ALLOWED_ERROR);
    }

    @Override // defpackage.k29
    public List<String> getColumnNames() {
        return this.$$delegate_0.getColumnNames();
    }

    @Override // defpackage.k29
    public int getColumnType(int index) {
        throw new IllegalStateException(ONLY_BIND_CALLS_ALLOWED_ERROR);
    }

    @Override // defpackage.k29
    public double getDouble(int index) {
        throw new IllegalStateException(ONLY_BIND_CALLS_ALLOWED_ERROR);
    }

    @Override // defpackage.k29
    public float getFloat(int index) {
        return this.$$delegate_0.getFloat(index);
    }

    @Override // defpackage.k29
    public int getInt(int index) {
        return this.$$delegate_0.getInt(index);
    }

    @Override // defpackage.k29
    public long getLong(int index) {
        throw new IllegalStateException(ONLY_BIND_CALLS_ALLOWED_ERROR);
    }

    @Override // defpackage.k29
    public String getText(int index) {
        throw new IllegalStateException(ONLY_BIND_CALLS_ALLOWED_ERROR);
    }

    @Override // defpackage.k29
    public boolean isNull(int index) {
        throw new IllegalStateException(ONLY_BIND_CALLS_ALLOWED_ERROR);
    }

    @Override // defpackage.k29
    public void reset() {
        throw new IllegalStateException(ONLY_BIND_CALLS_ALLOWED_ERROR);
    }

    @Override // defpackage.k29
    public boolean step() {
        throw new IllegalStateException(ONLY_BIND_CALLS_ALLOWED_ERROR);
    }
}
