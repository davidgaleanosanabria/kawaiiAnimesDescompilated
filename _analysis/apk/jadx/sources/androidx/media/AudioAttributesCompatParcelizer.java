package androidx.media;

import defpackage.jlb;
import defpackage.llb;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(jlb jlbVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        llb llbVarH = audioAttributesCompat.a;
        if (jlbVar.e(1)) {
            llbVarH = jlbVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) llbVarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, jlb jlbVar) {
        jlbVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        jlbVar.i(1);
        jlbVar.l(audioAttributesImpl);
    }
}
