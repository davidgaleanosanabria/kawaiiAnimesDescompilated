package android.support.v4.media;

import androidx.media.AudioAttributesCompat;
import defpackage.jlb;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer extends androidx.media.AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(jlb jlbVar) {
        return androidx.media.AudioAttributesCompatParcelizer.read(jlbVar);
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, jlb jlbVar) {
        androidx.media.AudioAttributesCompatParcelizer.write(audioAttributesCompat, jlbVar);
    }
}
