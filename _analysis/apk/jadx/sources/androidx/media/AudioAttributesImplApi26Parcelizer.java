package androidx.media;

import android.media.AudioAttributes;
import defpackage.jlb;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(jlb jlbVar) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) jlbVar.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = jlbVar.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, jlb jlbVar) {
        jlbVar.getClass();
        jlbVar.k(audioAttributesImplApi26.a, 1);
        jlbVar.j(audioAttributesImplApi26.b, 2);
    }
}
