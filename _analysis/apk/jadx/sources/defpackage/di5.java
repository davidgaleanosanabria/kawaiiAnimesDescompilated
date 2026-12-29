package defpackage;

import kotlin.Metadata;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\r\u001a\u00020\n2\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0010¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006\u0082\u0001\u0002\u0015\u0016¨\u0006\u0017"}, d2 = {"Ldi5;", "Lzg5;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "Loab;", "appendTo$org_jetbrains_kotlinx_kotlinx_serialization_json", "(Ljava/lang/StringBuilder;)V", "appendTo", "", "isString", "()Z", "getContent", "content", "Companion", "a", "Lrh5;", "Lxh5;", "org.jetbrains.kotlinx:kotlinx-serialization-json"}, k = 1, mv = {2, 4, 0}, xi = 48)
@of9(with = gi5.class)
public abstract class di5 extends zg5 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    private di5() {
        super(null);
    }

    @Override // defpackage.zg5
    public void appendTo$org_jetbrains_kotlinx_kotlinx_serialization_json(StringBuilder builder) {
        builder.getClass();
        builder.append(getContent());
    }

    public abstract String getContent();

    public abstract boolean isString();

    public String toString() {
        return getContent();
    }

    /* JADX INFO: renamed from: di5$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    public static final class Companion {
        public /* synthetic */ Companion(fu2 fu2Var) {
            this();
        }

        public final KSerializer serializer() {
            return gi5.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ di5(fu2 fu2Var) {
        this();
    }
}
