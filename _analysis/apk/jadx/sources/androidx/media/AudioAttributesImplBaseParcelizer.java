package androidx.media;

import defpackage.jlb;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(jlb jlbVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = 0;
        audioAttributesImplBase.b = 0;
        audioAttributesImplBase.c = 0;
        audioAttributesImplBase.d = -1;
        audioAttributesImplBase.a = jlbVar.f(0, 1);
        audioAttributesImplBase.b = jlbVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = jlbVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = jlbVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, jlb jlbVar) {
        jlbVar.getClass();
        jlbVar.j(audioAttributesImplBase.a, 1);
        jlbVar.j(audioAttributesImplBase.b, 2);
        jlbVar.j(audioAttributesImplBase.c, 3);
        jlbVar.j(audioAttributesImplBase.d, 4);
    }
}
