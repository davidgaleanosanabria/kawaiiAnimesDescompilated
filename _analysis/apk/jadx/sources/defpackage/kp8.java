package defpackage;

import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kp8 extends df4 implements vd4 {
    public static final kp8 D = new kp8(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        Member member = (Member) obj;
        member.getClass();
        return Boolean.valueOf(member.isSynthetic());
    }
}
