package androidx.media;

import android.media.AudioAttributes;
import defpackage.jlb;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(jlb jlbVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) jlbVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = jlbVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, jlb jlbVar) {
        jlbVar.getClass();
        jlbVar.k(audioAttributesImplApi21.a, 1);
        jlbVar.j(audioAttributesImplApi21.b, 2);
    }
}
