package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class eu3 {
    public static final byte[] A;
    public static final byte[] B;
    public static final byte[] C;
    public static final String[] D;
    public static final int[] E;
    public static final byte[] F;
    public static final bu3 G;
    public static final bu3[][] H;
    public static final bu3[] I;
    public static final HashMap[] J;
    public static final HashMap[] K;
    public static final Set L;
    public static final HashMap M;
    public static final Charset N;
    public static final byte[] O;
    public static final byte[] P;
    public static final boolean n = Log.isLoggable("ExifInterface", 3);
    public static final int[] o;
    public static final int[] p;
    public static final byte[] q;
    public static final byte[] r;
    public static final byte[] s;
    public static final byte[] t;
    public static final byte[] u;
    public static final byte[] v;
    public static final byte[] w;
    public static final byte[] x;
    public static final byte[] y;
    public static final byte[] z;
    public final FileDescriptor a;
    public final AssetManager.AssetInputStream b;
    public int c;
    public final boolean d;
    public final HashMap[] e;
    public final HashSet f;
    public ByteOrder g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;
    public au3 m;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        o = new int[]{8, 8, 8};
        p = new int[]{8};
        q = new byte[]{-1, -40, -1};
        r = new byte[]{102, 116, 121, 112};
        s = new byte[]{109, 105, 102, 49};
        t = new byte[]{104, 101, 105, 99};
        u = new byte[]{97, 118, 105, 102};
        v = new byte[]{97, 118, 105, 115};
        w = new byte[]{79, 76, 89, 77, 80, 0};
        x = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        y = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        z = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        A = new byte[]{82, 73, 70, 70};
        B = new byte[]{87, 69, 66, 80};
        C = new byte[]{69, 88, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        D = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        E = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        F = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        bu3[] bu3VarArr = {new bu3("NewSubfileType", 254, 4), new bu3("SubfileType", 255, 4), new bu3(256, 3, 4, "ImageWidth"), new bu3(257, 3, 4, "ImageLength"), new bu3("BitsPerSample", 258, 3), new bu3("Compression", 259, 3), new bu3("PhotometricInterpretation", 262, 3), new bu3("ImageDescription", 270, 2), new bu3("Make", 271, 2), new bu3("Model", 272, 2), new bu3(273, 3, 4, "StripOffsets"), new bu3("Orientation", 274, 3), new bu3("SamplesPerPixel", 277, 3), new bu3(278, 3, 4, "RowsPerStrip"), new bu3(279, 3, 4, "StripByteCounts"), new bu3("XResolution", 282, 5), new bu3("YResolution", 283, 5), new bu3("PlanarConfiguration", 284, 3), new bu3("ResolutionUnit", 296, 3), new bu3("TransferFunction", 301, 3), new bu3("Software", 305, 2), new bu3("DateTime", 306, 2), new bu3("Artist", 315, 2), new bu3("WhitePoint", 318, 5), new bu3("PrimaryChromaticities", 319, 5), new bu3("SubIFDPointer", 330, 4), new bu3("JPEGInterchangeFormat", 513, 4), new bu3("JPEGInterchangeFormatLength", 514, 4), new bu3("YCbCrCoefficients", 529, 5), new bu3("YCbCrSubSampling", 530, 3), new bu3("YCbCrPositioning", 531, 3), new bu3("ReferenceBlackWhite", 532, 5), new bu3("Copyright", 33432, 2), new bu3("ExifIFDPointer", 34665, 4), new bu3("GPSInfoIFDPointer", 34853, 4), new bu3("SensorTopBorder", 4, 4), new bu3("SensorLeftBorder", 5, 4), new bu3("SensorBottomBorder", 6, 4), new bu3("SensorRightBorder", 7, 4), new bu3("ISO", 23, 3), new bu3("JpgFromRaw", 46, 7), new bu3("Xmp", 700, 1)};
        bu3[] bu3VarArr2 = {new bu3("ExposureTime", 33434, 5), new bu3("FNumber", 33437, 5), new bu3("ExposureProgram", 34850, 3), new bu3("SpectralSensitivity", 34852, 2), new bu3("PhotographicSensitivity", 34855, 3), new bu3("OECF", 34856, 7), new bu3("SensitivityType", 34864, 3), new bu3("StandardOutputSensitivity", 34865, 4), new bu3("RecommendedExposureIndex", 34866, 4), new bu3("ISOSpeed", 34867, 4), new bu3("ISOSpeedLatitudeyyy", 34868, 4), new bu3("ISOSpeedLatitudezzz", 34869, 4), new bu3("ExifVersion", 36864, 2), new bu3("DateTimeOriginal", 36867, 2), new bu3("DateTimeDigitized", 36868, 2), new bu3("OffsetTime", 36880, 2), new bu3("OffsetTimeOriginal", 36881, 2), new bu3("OffsetTimeDigitized", 36882, 2), new bu3("ComponentsConfiguration", 37121, 7), new bu3("CompressedBitsPerPixel", 37122, 5), new bu3("ShutterSpeedValue", 37377, 10), new bu3("ApertureValue", 37378, 5), new bu3("BrightnessValue", 37379, 10), new bu3("ExposureBiasValue", 37380, 10), new bu3("MaxApertureValue", 37381, 5), new bu3("SubjectDistance", 37382, 5), new bu3("MeteringMode", 37383, 3), new bu3("LightSource", 37384, 3), new bu3("Flash", 37385, 3), new bu3("FocalLength", 37386, 5), new bu3("SubjectArea", 37396, 3), new bu3("MakerNote", 37500, 7), new bu3("UserComment", 37510, 7), new bu3("SubSecTime", 37520, 2), new bu3("SubSecTimeOriginal", 37521, 2), new bu3("SubSecTimeDigitized", 37522, 2), new bu3("FlashpixVersion", 40960, 7), new bu3("ColorSpace", 40961, 3), new bu3(40962, 3, 4, "PixelXDimension"), new bu3(40963, 3, 4, "PixelYDimension"), new bu3("RelatedSoundFile", 40964, 2), new bu3("InteroperabilityIFDPointer", 40965, 4), new bu3("FlashEnergy", 41483, 5), new bu3("SpatialFrequencyResponse", 41484, 7), new bu3("FocalPlaneXResolution", 41486, 5), new bu3("FocalPlaneYResolution", 41487, 5), new bu3("FocalPlaneResolutionUnit", 41488, 3), new bu3("SubjectLocation", 41492, 3), new bu3("ExposureIndex", 41493, 5), new bu3("SensingMethod", 41495, 3), new bu3("FileSource", 41728, 7), new bu3("SceneType", 41729, 7), new bu3("CFAPattern", 41730, 7), new bu3("CustomRendered", 41985, 3), new bu3("ExposureMode", 41986, 3), new bu3("WhiteBalance", 41987, 3), new bu3("DigitalZoomRatio", 41988, 5), new bu3("FocalLengthIn35mmFilm", 41989, 3), new bu3("SceneCaptureType", 41990, 3), new bu3("GainControl", 41991, 3), new bu3("Contrast", 41992, 3), new bu3("Saturation", 41993, 3), new bu3("Sharpness", 41994, 3), new bu3("DeviceSettingDescription", 41995, 7), new bu3("SubjectDistanceRange", 41996, 3), new bu3("ImageUniqueID", 42016, 2), new bu3("CameraOwnerName", 42032, 2), new bu3("BodySerialNumber", 42033, 2), new bu3("LensSpecification", 42034, 5), new bu3("LensMake", 42035, 2), new bu3("LensModel", 42036, 2), new bu3("Gamma", 42240, 5), new bu3("DNGVersion", 50706, 1), new bu3(50720, 3, 4, "DefaultCropSize")};
        bu3[] bu3VarArr3 = {new bu3("GPSVersionID", 0, 1), new bu3("GPSLatitudeRef", 1, 2), new bu3(2, 5, 10, "GPSLatitude"), new bu3("GPSLongitudeRef", 3, 2), new bu3(4, 5, 10, "GPSLongitude"), new bu3("GPSAltitudeRef", 5, 1), new bu3("GPSAltitude", 6, 5), new bu3("GPSTimeStamp", 7, 5), new bu3("GPSSatellites", 8, 2), new bu3("GPSStatus", 9, 2), new bu3("GPSMeasureMode", 10, 2), new bu3("GPSDOP", 11, 5), new bu3("GPSSpeedRef", 12, 2), new bu3("GPSSpeed", 13, 5), new bu3("GPSTrackRef", 14, 2), new bu3("GPSTrack", 15, 5), new bu3("GPSImgDirectionRef", 16, 2), new bu3("GPSImgDirection", 17, 5), new bu3("GPSMapDatum", 18, 2), new bu3("GPSDestLatitudeRef", 19, 2), new bu3("GPSDestLatitude", 20, 5), new bu3("GPSDestLongitudeRef", 21, 2), new bu3("GPSDestLongitude", 22, 5), new bu3("GPSDestBearingRef", 23, 2), new bu3("GPSDestBearing", 24, 5), new bu3("GPSDestDistanceRef", 25, 2), new bu3("GPSDestDistance", 26, 5), new bu3("GPSProcessingMethod", 27, 7), new bu3("GPSAreaInformation", 28, 7), new bu3("GPSDateStamp", 29, 2), new bu3("GPSDifferential", 30, 3), new bu3("GPSHPositioningError", 31, 5)};
        bu3[] bu3VarArr4 = {new bu3("InteroperabilityIndex", 1, 2)};
        bu3[] bu3VarArr5 = {new bu3("NewSubfileType", 254, 4), new bu3("SubfileType", 255, 4), new bu3(256, 3, 4, "ThumbnailImageWidth"), new bu3(257, 3, 4, "ThumbnailImageLength"), new bu3("BitsPerSample", 258, 3), new bu3("Compression", 259, 3), new bu3("PhotometricInterpretation", 262, 3), new bu3("ImageDescription", 270, 2), new bu3("Make", 271, 2), new bu3("Model", 272, 2), new bu3(273, 3, 4, "StripOffsets"), new bu3("ThumbnailOrientation", 274, 3), new bu3("SamplesPerPixel", 277, 3), new bu3(278, 3, 4, "RowsPerStrip"), new bu3(279, 3, 4, "StripByteCounts"), new bu3("XResolution", 282, 5), new bu3("YResolution", 283, 5), new bu3("PlanarConfiguration", 284, 3), new bu3("ResolutionUnit", 296, 3), new bu3("TransferFunction", 301, 3), new bu3("Software", 305, 2), new bu3("DateTime", 306, 2), new bu3("Artist", 315, 2), new bu3("WhitePoint", 318, 5), new bu3("PrimaryChromaticities", 319, 5), new bu3("SubIFDPointer", 330, 4), new bu3("JPEGInterchangeFormat", 513, 4), new bu3("JPEGInterchangeFormatLength", 514, 4), new bu3("YCbCrCoefficients", 529, 5), new bu3("YCbCrSubSampling", 530, 3), new bu3("YCbCrPositioning", 531, 3), new bu3("ReferenceBlackWhite", 532, 5), new bu3("Copyright", 33432, 2), new bu3("ExifIFDPointer", 34665, 4), new bu3("GPSInfoIFDPointer", 34853, 4), new bu3("DNGVersion", 50706, 1), new bu3(50720, 3, 4, "DefaultCropSize")};
        G = new bu3("StripOffsets", 273, 3);
        H = new bu3[][]{bu3VarArr, bu3VarArr2, bu3VarArr3, bu3VarArr4, bu3VarArr5, bu3VarArr, new bu3[]{new bu3("ThumbnailImage", 256, 7), new bu3("CameraSettingsIFDPointer", 8224, 4), new bu3("ImageProcessingIFDPointer", 8256, 4)}, new bu3[]{new bu3("PreviewImageStart", 257, 4), new bu3("PreviewImageLength", 258, 4)}, new bu3[]{new bu3("AspectFrame", 4371, 3)}, new bu3[]{new bu3("ColorSpace", 55, 3)}};
        I = new bu3[]{new bu3("SubIFDPointer", 330, 4), new bu3("ExifIFDPointer", 34665, 4), new bu3("GPSInfoIFDPointer", 34853, 4), new bu3("InteroperabilityIFDPointer", 40965, 4), new bu3("CameraSettingsIFDPointer", 8224, 1), new bu3("ImageProcessingIFDPointer", 8256, 1)};
        J = new HashMap[10];
        K = new HashMap[10];
        L = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        M = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        N = charsetForName;
        O = "Exif\u0000\u0000".getBytes(charsetForName);
        P = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            bu3[][] bu3VarArr6 = H;
            if (i >= bu3VarArr6.length) {
                HashMap map = M;
                bu3[] bu3VarArr7 = I;
                map.put(Integer.valueOf(bu3VarArr7[0].a), 5);
                map.put(Integer.valueOf(bu3VarArr7[1].a), 1);
                map.put(Integer.valueOf(bu3VarArr7[2].a), 2);
                map.put(Integer.valueOf(bu3VarArr7[3].a), 3);
                map.put(Integer.valueOf(bu3VarArr7[4].a), 7);
                map.put(Integer.valueOf(bu3VarArr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            J[i] = new HashMap();
            K[i] = new HashMap();
            for (bu3 bu3Var : bu3VarArr6[i]) {
                J[i].put(Integer.valueOf(bu3Var.a), bu3Var);
                K[i].put(bu3Var.b, bu3Var);
            }
            i++;
        }
    }

    public eu3(InputStream inputStream) throws Throwable {
        bu3[][] bu3VarArr = H;
        this.e = new HashMap[bu3VarArr.length];
        this.f = new HashSet(bu3VarArr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        this.d = false;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.b = (AssetManager.AssetInputStream) inputStream;
            this.a = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.b = null;
                this.a = fileInputStream.getFD();
            } catch (Exception unused) {
                this.b = null;
                this.a = null;
            }
        } else {
            this.b = null;
            this.a = null;
        }
        boolean z2 = this.d;
        boolean z3 = n;
        for (int i = 0; i < bu3VarArr.length; i++) {
            try {
                try {
                    this.e[i] = new HashMap();
                } catch (IOException | UnsupportedOperationException unused2) {
                    a();
                    if (!z3) {
                        return;
                    }
                }
            } catch (Throwable th) {
                a();
                if (z3) {
                    q();
                }
                throw th;
            }
        }
        if (!z2) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.c = f(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i2 = this.c;
        if (i2 == 4 || i2 == 9 || i2 == 13 || i2 == 14) {
            zt3 zt3Var = new zt3(inputStream);
            int i3 = this.c;
            if (i3 == 4) {
                e(zt3Var, 0, 0);
            } else if (i3 == 13) {
                h(zt3Var);
            } else if (i3 == 9) {
                i(zt3Var);
            } else if (i3 == 14) {
                m(zt3Var);
            }
        } else {
            du3 du3Var = new du3(inputStream);
            if (z2) {
                if (!l(du3Var)) {
                    a();
                    if (!z3) {
                        return;
                    }
                }
                q();
            }
            int i4 = this.c;
            if (i4 == 12 || i4 == 15) {
                d(du3Var, i4);
            } else if (i4 == 7) {
                g(du3Var);
            } else if (i4 == 10) {
                k(du3Var);
            } else {
                j(du3Var);
            }
            du3Var.d(this.i);
            v(du3Var);
        }
        a();
        if (!z3) {
            return;
        }
        q();
    }

    public static ByteOrder r(zt3 zt3Var) throws IOException {
        short s2 = zt3Var.readShort();
        if (s2 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        l24.i(Integer.toHexString(s2), "Invalid byte order: ");
        return null;
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.e;
        if (strB != null && b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strB.concat("\u0000").getBytes(N);
            map.put("DateTime", new au3(bytes, 2, bytes.length));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", au3.a(0L, this.g));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", au3.a(0L, this.g));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", au3.a(0L, this.g));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", au3.a(0L, this.g));
        }
    }

    public final String b(String str) {
        au3 au3VarC = c(str);
        if (au3VarC != null) {
            if (str.equals("GPSTimeStamp")) {
                int i = au3VarC.a;
                if (i == 5 || i == 10) {
                    cu3[] cu3VarArr = (cu3[]) au3VarC.g(this.g);
                    if (cu3VarArr == null || cu3VarArr.length != 3) {
                        Arrays.toString(cu3VarArr);
                        return null;
                    }
                    cu3 cu3Var = cu3VarArr[0];
                    Integer numValueOf = Integer.valueOf((int) (cu3Var.a / cu3Var.b));
                    cu3 cu3Var2 = cu3VarArr[1];
                    Integer numValueOf2 = Integer.valueOf((int) (cu3Var2.a / cu3Var2.b));
                    cu3 cu3Var3 = cu3VarArr[2];
                    return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (cu3Var3.a / cu3Var3.b)));
                }
            } else {
                if (!L.contains(str)) {
                    return au3VarC.f(this.g);
                }
                try {
                    return Double.toString(au3VarC.d(this.g));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    public final au3 c(String str) {
        au3 au3Var;
        int i;
        au3 au3Var2;
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i = this.c) != 4 && ((i == 9 || i == 15 || i == 12 || i == 13) && (au3Var2 = this.m) != null)) {
            return au3Var2;
        }
        for (int i2 = 0; i2 < H.length; i2++) {
            au3 au3Var3 = (au3) this.e[i2].get(str);
            if (au3Var3 != null) {
                return au3Var3;
            }
        }
        if (!"Xmp".equals(str) || (au3Var = this.m) == null) {
            return null;
        }
        return au3Var;
    }

    public final void d(du3 du3Var, int i) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 28) {
            rj6.u("Reading EXIF from HEIC files is supported from SDK 28 and above");
            return;
        }
        if (i == 15 && i3 < 31) {
            rj6.u("Reading EXIF from AVIF files is supported from SDK 31 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new yt3(du3Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.e;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", au3.c(Integer.parseInt(strExtractMetadata), this.g));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", au3.c(Integer.parseInt(strExtractMetadata3), this.g));
                }
                if (strExtractMetadata2 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata2);
                    if (i4 == 90) {
                        i2 = 6;
                    } else if (i4 != 180) {
                        i2 = i4 != 270 ? 1 : 8;
                    } else {
                        i2 = 3;
                    }
                    mapArr[0].put("Orientation", au3.c(i2, this.g));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i5 = Integer.parseInt(strExtractMetadata4);
                    int i6 = Integer.parseInt(strExtractMetadata5);
                    if (i6 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    du3Var.d(i5);
                    byte[] bArr = new byte[6];
                    du3Var.readFully(bArr);
                    int i7 = i5 + 6;
                    int i8 = i6 - 6;
                    if (!Arrays.equals(bArr, O)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i8];
                    du3Var.readFully(bArr2);
                    this.i = i7;
                    s(0, bArr2);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i9 = Integer.parseInt(strExtractMetadata8);
                    int i10 = Integer.parseInt(strExtractMetadata9);
                    long j = i9;
                    du3Var.d(j);
                    byte[] bArr3 = new byte[i10];
                    du3Var.readFully(bArr3);
                    this.m = new au3(j, bArr3, 1, i10);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
                throw th;
            } catch (IOException unused2) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005f A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106 A[LOOP:0: B:10:0x0024->B:50:0x0106, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x010c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x0051. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0054. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x0057. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void e(defpackage.zt3 r19, int r20, int r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu3.e(zt3, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    public final int f(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        zt3 zt3Var;
        int i2;
        zt3 zt3Var2;
        int i3;
        int i4;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i5 = 0;
        while (true) {
            byte[] bArr2 = q;
            if (i5 >= bArr2.length) {
                return 4;
            }
            if (bArr[i5] != bArr2[i5]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i6 = 0; i6 < bytes.length; i6++) {
                    if (bArr[i6] != bytes[i6]) {
                        zt3 zt3Var3 = null;
                        try {
                            zt3Var = new zt3(bArr);
                            try {
                                try {
                                    long j2 = zt3Var.readInt();
                                    byte[] bArr3 = new byte[4];
                                    zt3Var.readFully(bArr3);
                                    if (Arrays.equals(bArr3, r)) {
                                        if (j2 == 1) {
                                            j2 = zt3Var.readLong();
                                            j = 16;
                                            if (j2 < 16) {
                                                zt3Var.close();
                                                i = 0;
                                                i2 = 0;
                                            }
                                        } else {
                                            j = 8;
                                        }
                                        if (j2 > 5000) {
                                            j2 = 5000;
                                        }
                                        long j3 = j2 - j;
                                        if (j3 < 8) {
                                            zt3Var.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            byte[] bArr4 = new byte[4];
                                            long j4 = 0;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            boolean z4 = false;
                                            while (true) {
                                                if (j4 < j3 / 4) {
                                                    try {
                                                        zt3Var.readFully(bArr4);
                                                        if (j4 != 1) {
                                                            i = 0;
                                                            try {
                                                                if (Arrays.equals(bArr4, s)) {
                                                                    z2 = true;
                                                                } else if (Arrays.equals(bArr4, t)) {
                                                                    z3 = true;
                                                                } else if (Arrays.equals(bArr4, u) || Arrays.equals(bArr4, v)) {
                                                                    z4 = true;
                                                                }
                                                                if (!z2) {
                                                                    continue;
                                                                } else if (z3) {
                                                                    zt3Var.close();
                                                                    i2 = 12;
                                                                } else if (z4) {
                                                                    zt3Var.close();
                                                                    i2 = 15;
                                                                }
                                                            } catch (Exception unused) {
                                                                if (zt3Var != null) {
                                                                    zt3Var.close();
                                                                }
                                                                i2 = i;
                                                            }
                                                        }
                                                        j4++;
                                                    } catch (EOFException unused2) {
                                                        i = 0;
                                                        zt3Var.close();
                                                        i2 = i;
                                                    }
                                                }
                                                i = 0;
                                                zt3Var.close();
                                                i2 = i;
                                            }
                                        }
                                    } else {
                                        zt3Var.close();
                                        i = 0;
                                        i2 = 0;
                                    }
                                } catch (Exception unused3) {
                                    i = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                zt3Var3 = zt3Var;
                                if (zt3Var3 != null) {
                                    zt3Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused4) {
                            i = 0;
                            zt3Var = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        try {
                            zt3Var2 = new zt3(bArr);
                            try {
                                ByteOrder byteOrderR = r(zt3Var2);
                                this.g = byteOrderR;
                                zt3Var2.F = byteOrderR;
                                short s2 = zt3Var2.readShort();
                                i3 = (s2 == 20306 || s2 == 21330) ? 1 : i;
                                zt3Var2.close();
                            } catch (Exception unused5) {
                                if (zt3Var2 != null) {
                                    zt3Var2.close();
                                }
                                i3 = i;
                            } catch (Throwable th3) {
                                th = th3;
                                zt3Var3 = zt3Var2;
                                if (zt3Var3 != null) {
                                    zt3Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused6) {
                            zt3Var2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (i3 != 0) {
                            return 7;
                        }
                        try {
                            zt3 zt3Var4 = new zt3(bArr);
                            try {
                                ByteOrder byteOrderR2 = r(zt3Var4);
                                this.g = byteOrderR2;
                                zt3Var4.F = byteOrderR2;
                                i4 = zt3Var4.readShort() != 85 ? i : 1;
                                zt3Var4.close();
                            } catch (Exception unused7) {
                                zt3Var3 = zt3Var4;
                                if (zt3Var3 != null) {
                                    zt3Var3.close();
                                }
                                i4 = i;
                            } catch (Throwable th5) {
                                th = th5;
                                zt3Var3 = zt3Var4;
                                if (zt3Var3 != null) {
                                    zt3Var3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused8) {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i4 != 0) {
                            return 10;
                        }
                        int i7 = i;
                        while (true) {
                            byte[] bArr5 = y;
                            if (i7 >= bArr5.length) {
                                return 13;
                            }
                            if (bArr[i7] != bArr5[i7]) {
                                int i8 = i;
                                while (true) {
                                    byte[] bArr6 = A;
                                    if (i8 >= bArr6.length) {
                                        int i9 = i;
                                        while (true) {
                                            byte[] bArr7 = B;
                                            if (i9 >= bArr7.length) {
                                                return 14;
                                            }
                                            if (bArr[bArr6.length + i9 + 4] != bArr7[i9]) {
                                                break;
                                            }
                                            i9++;
                                        }
                                    } else {
                                        if (bArr[i8] != bArr6[i8]) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                return i;
                            }
                            i7++;
                        }
                    }
                }
                return 9;
            }
            i5++;
        }
    }

    public final void g(du3 du3Var) throws IOException {
        int i;
        int i2;
        j(du3Var);
        HashMap[] mapArr = this.e;
        au3 au3Var = (au3) mapArr[1].get("MakerNote");
        if (au3Var != null) {
            du3 du3Var2 = new du3(au3Var.d);
            du3Var2.F = this.g;
            byte[] bArr = w;
            byte[] bArr2 = new byte[bArr.length];
            du3Var2.readFully(bArr2);
            du3Var2.d(0L);
            byte[] bArr3 = x;
            byte[] bArr4 = new byte[bArr3.length];
            du3Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                du3Var2.d(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                du3Var2.d(12L);
            }
            t(du3Var2, 6);
            au3 au3Var2 = (au3) mapArr[7].get("PreviewImageStart");
            au3 au3Var3 = (au3) mapArr[7].get("PreviewImageLength");
            if (au3Var2 != null && au3Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", au3Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", au3Var3);
            }
            au3 au3Var4 = (au3) mapArr[8].get("AspectFrame");
            if (au3Var4 != null) {
                int[] iArr = (int[]) au3Var4.g(this.g);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                au3 au3VarC = au3.c(i5, this.g);
                au3 au3VarC2 = au3.c(i6, this.g);
                mapArr[0].put("ImageWidth", au3VarC);
                mapArr[0].put("ImageLength", au3VarC2);
            }
        }
    }

    public final void h(zt3 zt3Var) throws IOException {
        if (n) {
            Objects.toString(zt3Var);
        }
        zt3Var.F = ByteOrder.BIG_ENDIAN;
        int i = zt3Var.E;
        zt3Var.b(y.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (z2 && z3) {
                return;
            }
            try {
                int i2 = zt3Var.readInt();
                int i3 = zt3Var.readInt();
                int i4 = zt3Var.E;
                int i5 = i4 + i2 + 4;
                int i6 = i4 - i;
                if (i6 == 16 && i3 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i3 == 1229278788) {
                    return;
                }
                if (i3 == 1700284774 && !z2) {
                    this.i = i6;
                    byte[] bArr = new byte[i2];
                    zt3Var.readFully(bArr);
                    int i7 = zt3Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i3 >>> 24);
                    crc32.update(i3 >>> 16);
                    crc32.update(i3 >>> 8);
                    crc32.update(i3);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i7) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i7 + ", calculated CRC value: " + crc32.getValue());
                    }
                    s(0, bArr);
                    y();
                    v(new zt3(bArr));
                    z2 = true;
                } else if (i3 == 1767135348 && !z3) {
                    byte[] bArr2 = z;
                    if (i2 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        zt3Var.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i8 = zt3Var.E - i;
                            int i9 = i2 - length;
                            byte[] bArr4 = new byte[i9];
                            zt3Var.readFully(bArr4);
                            this.m = new au3(i8, bArr4, 1, i9);
                            z3 = true;
                        }
                    }
                }
                zt3Var.b(i5 - zt3Var.E);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
    }

    public final void i(zt3 zt3Var) throws IOException {
        if (n) {
            Objects.toString(zt3Var);
        }
        zt3Var.b(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        zt3Var.readFully(bArr);
        zt3Var.readFully(bArr2);
        zt3Var.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        zt3Var.b(i - zt3Var.E);
        zt3Var.readFully(bArr4);
        e(new zt3(bArr4), i, 5);
        zt3Var.b(i3 - zt3Var.E);
        zt3Var.F = ByteOrder.BIG_ENDIAN;
        int i4 = zt3Var.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = zt3Var.readUnsignedShort();
            int unsignedShort2 = zt3Var.readUnsignedShort();
            if (unsignedShort == G.a) {
                short s2 = zt3Var.readShort();
                short s3 = zt3Var.readShort();
                au3 au3VarC = au3.c(s2, this.g);
                au3 au3VarC2 = au3.c(s3, this.g);
                HashMap[] mapArr = this.e;
                mapArr[0].put("ImageLength", au3VarC);
                mapArr[0].put("ImageWidth", au3VarC2);
                return;
            }
            zt3Var.b(unsignedShort2);
        }
    }

    public final void j(du3 du3Var) throws IOException {
        p(du3Var);
        t(du3Var, 0);
        x(du3Var, 0);
        x(du3Var, 5);
        x(du3Var, 4);
        y();
        if (this.c == 8) {
            HashMap[] mapArr = this.e;
            au3 au3Var = (au3) mapArr[1].get("MakerNote");
            if (au3Var != null) {
                du3 du3Var2 = new du3(au3Var.d);
                du3Var2.F = this.g;
                du3Var2.b(6);
                t(du3Var2, 9);
                au3 au3Var2 = (au3) mapArr[9].get("ColorSpace");
                if (au3Var2 != null) {
                    mapArr[1].put("ColorSpace", au3Var2);
                }
            }
        }
    }

    public final void k(du3 du3Var) throws IOException {
        if (n) {
            Objects.toString(du3Var);
        }
        j(du3Var);
        HashMap[] mapArr = this.e;
        au3 au3Var = (au3) mapArr[0].get("JpgFromRaw");
        if (au3Var != null) {
            e(new zt3(au3Var.d), (int) au3Var.c, 5);
        }
        au3 au3Var2 = (au3) mapArr[0].get("ISO");
        au3 au3Var3 = (au3) mapArr[1].get("PhotographicSensitivity");
        if (au3Var2 == null || au3Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", au3Var2);
    }

    public final boolean l(du3 du3Var) throws IOException {
        byte[] bArr = O;
        byte[] bArr2 = new byte[bArr.length];
        du3Var.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i = 0;
        while (true) {
            if (i == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length << 1);
            }
            int i2 = du3Var.D.read(bArrCopyOf, i, bArrCopyOf.length - i);
            if (i2 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i);
                this.i = bArr.length;
                s(0, bArrCopyOf2);
                return true;
            }
            i += i2;
            du3Var.E += i2;
        }
    }

    public final void m(zt3 zt3Var) throws IOException {
        if (n) {
            Objects.toString(zt3Var);
        }
        zt3Var.F = ByteOrder.LITTLE_ENDIAN;
        zt3Var.b(A.length);
        int i = zt3Var.readInt() + 8;
        byte[] bArr = B;
        zt3Var.b(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                zt3Var.readFully(bArr2);
                int i2 = zt3Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(C, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i2];
                    zt3Var.readFully(bArrCopyOfRange);
                    byte[] bArr3 = O;
                    if (rd8.A(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i2);
                    }
                    this.i = i3;
                    s(0, bArrCopyOfRange);
                    v(new zt3(bArrCopyOfRange));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                zt3Var.b(i2);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    public final void n(zt3 zt3Var, HashMap map) throws IOException {
        au3 au3Var = (au3) map.get("JPEGInterchangeFormat");
        au3 au3Var2 = (au3) map.get("JPEGInterchangeFormatLength");
        if (au3Var == null || au3Var2 == null) {
            return;
        }
        int iE = au3Var.e(this.g);
        int iE2 = au3Var2.e(this.g);
        if (this.c == 7) {
            iE += this.j;
        }
        if (iE <= 0 || iE2 <= 0 || this.b != null || this.a != null) {
            return;
        }
        zt3Var.b(iE);
        zt3Var.readFully(new byte[iE2]);
    }

    public final boolean o(HashMap map) {
        au3 au3Var = (au3) map.get("ImageLength");
        au3 au3Var2 = (au3) map.get("ImageWidth");
        if (au3Var == null || au3Var2 == null) {
            return false;
        }
        return au3Var.e(this.g) <= 512 && au3Var2.e(this.g) <= 512;
    }

    public final void p(du3 du3Var) throws IOException {
        ByteOrder byteOrderR = r(du3Var);
        this.g = byteOrderR;
        du3Var.F = byteOrderR;
        int unsignedShort = du3Var.readUnsignedShort();
        int i = this.c;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            l24.i(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i2 = du3Var.readInt();
        if (i2 < 8) {
            l24.j(dl4.g(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            du3Var.b(i3);
        }
    }

    public final void q() throws Throwable {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.e;
            if (i >= mapArr.length) {
                return;
            }
            mapArr[i].size();
            for (Map.Entry entry : mapArr[i].entrySet()) {
                au3 au3Var = (au3) entry.getValue();
                au3Var.toString();
                au3Var.f(this.g);
            }
            i++;
        }
    }

    public final void s(int i, byte[] bArr) throws IOException {
        du3 du3Var = new du3(bArr);
        p(du3Var);
        t(du3Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:92:0x018f  */
    public final void t(du3 du3Var, int i) throws IOException {
        boolean z2;
        HashMap[] mapArr;
        bu3 bu3Var;
        HashMap[] mapArr2;
        long j;
        boolean z3;
        HashMap[] mapArr3;
        bu3 bu3Var2;
        int unsignedShort;
        long j2;
        int i2;
        int i3;
        Integer numValueOf = Integer.valueOf(du3Var.E);
        HashSet hashSet = this.f;
        hashSet.add(numValueOf);
        short s2 = du3Var.readShort();
        if (s2 > 0) {
            short s3 = 0;
            while (true) {
                z2 = n;
                mapArr = this.e;
                if (s3 >= s2) {
                    break;
                }
                int unsignedShort2 = du3Var.readUnsignedShort();
                int unsignedShort3 = du3Var.readUnsignedShort();
                int i4 = du3Var.readInt();
                short s4 = s3;
                long j3 = ((long) du3Var.E) + 4;
                bu3 bu3Var3 = (bu3) J[i].get(Integer.valueOf(unsignedShort2));
                if (z2) {
                    String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), bu3Var3 != null ? bu3Var3.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i4));
                }
                if (bu3Var3 == null || unsignedShort3 <= 0) {
                    bu3Var = bu3Var3;
                    mapArr2 = mapArr;
                    j = 0;
                } else {
                    int[] iArr = E;
                    if (unsignedShort3 >= iArr.length) {
                        bu3Var = bu3Var3;
                        mapArr2 = mapArr;
                        j = 0;
                    } else {
                        byte b = bu3Var3.c;
                        if (b == 7 || unsignedShort3 == 7 || b == unsignedShort3 || (i3 = bu3Var3.d) == unsignedShort3 || (((b == 4 || i3 == 4) && unsignedShort3 == 3) || (((b == 9 || i3 == 9) && unsignedShort3 == 8) || ((b == 12 || i3 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = b;
                            }
                            mapArr2 = mapArr;
                            bu3Var = bu3Var3;
                            j = ((long) i4) * ((long) iArr[unsignedShort3]);
                            z3 = j >= 0 && j <= 2147483647L;
                        } else {
                            if (z2) {
                                String str = D[unsignedShort3];
                            }
                            bu3Var = bu3Var3;
                            mapArr2 = mapArr;
                            j = 0;
                        }
                    }
                }
                if (z3) {
                    if (j > 4) {
                        int i5 = du3Var.readInt();
                        if (this.c == 7) {
                            mapArr3 = mapArr2;
                            bu3Var2 = bu3Var;
                            if ("MakerNote".equals(bu3Var2.b)) {
                                this.j = i5;
                            } else {
                                if (i == 6 && "ThumbnailImage".equals(bu3Var2.b)) {
                                    this.k = i5;
                                    this.l = i4;
                                    au3 au3VarC = au3.c(6, this.g);
                                    unsignedShort2 = unsignedShort2;
                                    au3 au3VarA = au3.a(this.k, this.g);
                                    au3 au3VarA2 = au3.a(this.l, this.g);
                                    mapArr3[4].put("Compression", au3VarC);
                                    mapArr3[4].put("JPEGInterchangeFormat", au3VarA);
                                    mapArr3[4].put("JPEGInterchangeFormatLength", au3VarA2);
                                }
                                du3Var.d(i5);
                            }
                        } else {
                            mapArr3 = mapArr2;
                            bu3Var2 = bu3Var;
                        }
                        du3Var.d(i5);
                    } else {
                        mapArr3 = mapArr2;
                        unsignedShort2 = unsignedShort2;
                        bu3Var2 = bu3Var;
                        i4 = i4;
                    }
                    Integer num = (Integer) M.get(Integer.valueOf(unsignedShort2));
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j2 = ((long) du3Var.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                unsignedShort = du3Var.readShort();
                            } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                                unsignedShort = du3Var.readInt();
                            } else {
                                j2 = -1;
                            }
                            if (z2 != 0) {
                                String.format("Offset: %d, tagName: %s", Long.valueOf(j2), bu3Var2.b);
                            }
                            if (j2 > 0 && (((i2 = du3Var.H) == -1 || j2 < i2) && !hashSet.contains(Integer.valueOf((int) j2)))) {
                                du3Var.d(j2);
                                t(du3Var, num.intValue());
                            }
                            du3Var.d(j3);
                        } else {
                            unsignedShort = du3Var.readUnsignedShort();
                        }
                        j2 = unsignedShort;
                        if (z2 != 0) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(j2), bu3Var2.b);
                        }
                        if (j2 > 0) {
                            du3Var.d(j2);
                            t(du3Var, num.intValue());
                        }
                        du3Var.d(j3);
                    } else {
                        int i6 = du3Var.E + this.i;
                        byte[] bArr = new byte[(int) j];
                        du3Var.readFully(bArr);
                        au3 au3Var = new au3(i6, bArr, unsignedShort3, i4);
                        HashMap map = mapArr3[i];
                        String str2 = bu3Var2.b;
                        map.put(str2, au3Var);
                        if ("DNGVersion".equals(str2)) {
                            this.c = 3;
                        }
                        if ((("Make".equals(str2) || "Model".equals(str2)) && au3Var.f(this.g).contains("PENTAX")) || ("Compression".equals(str2) && au3Var.e(this.g) == 65535)) {
                            this.c = 8;
                        }
                        if (du3Var.E != j3) {
                            du3Var.d(j3);
                        }
                    }
                } else {
                    du3Var.d(j3);
                }
                s3 = (short) (s4 + 1);
                s2 = s2;
            }
            int i7 = du3Var.readInt();
            if (z2) {
                String.format("nextIfdOffset: %d", Integer.valueOf(i7));
            }
            long j4 = i7;
            if (j4 <= 0 || hashSet.contains(Integer.valueOf(i7))) {
                return;
            }
            du3Var.d(j4);
            if (mapArr[4].isEmpty()) {
                t(du3Var, 4);
            } else if (mapArr[5].isEmpty()) {
                t(du3Var, 5);
            }
        }
    }

    public final void u(int i, String str, String str2) {
        HashMap[] mapArr = this.e;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, (au3) map.get(str));
        mapArr[i].remove(str);
    }

    public final void v(zt3 zt3Var) throws IOException {
        au3 au3Var;
        HashMap map = this.e[4];
        au3 au3Var2 = (au3) map.get("Compression");
        if (au3Var2 == null) {
            n(zt3Var, map);
            return;
        }
        int iE = au3Var2.e(this.g);
        if (iE != 1) {
            if (iE == 6) {
                n(zt3Var, map);
                return;
            } else if (iE != 7) {
                return;
            }
        }
        au3 au3Var3 = (au3) map.get("BitsPerSample");
        if (au3Var3 != null) {
            int[] iArr = (int[]) au3Var3.g(this.g);
            int[] iArr2 = o;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.c != 3 || (au3Var = (au3) map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iE2 = au3Var.e(this.g);
                if ((iE2 != 1 || !Arrays.equals(iArr, p)) && (iE2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            au3 au3Var4 = (au3) map.get("StripOffsets");
            au3 au3Var5 = (au3) map.get("StripByteCounts");
            if (au3Var4 == null || au3Var5 == null) {
                return;
            }
            long[] jArrB = rd8.b(au3Var4.g(this.g));
            long[] jArrB2 = rd8.b(au3Var5.g(this.g));
            if (jArrB == null || jArrB.length == 0 || jArrB2 == null || jArrB2.length == 0 || jArrB.length != jArrB2.length) {
                return;
            }
            long j = 0;
            for (long j2 : jArrB2) {
                j += j2;
            }
            byte[] bArr = new byte[(int) j];
            this.h = true;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < jArrB.length; i3++) {
                int i4 = (int) jArrB[i3];
                int i5 = (int) jArrB2[i3];
                if (i3 < jArrB.length - 1 && i4 + i5 != jArrB[i3 + 1]) {
                    this.h = false;
                }
                int i6 = i4 - i;
                if (i6 < 0) {
                    return;
                }
                try {
                    zt3Var.b(i6);
                    int i7 = i + i6;
                    byte[] bArr2 = new byte[i5];
                    zt3Var.readFully(bArr2);
                    i = i7 + i5;
                    System.arraycopy(bArr2, 0, bArr, i2, i5);
                    i2 += i5;
                } catch (EOFException unused) {
                    return;
                }
            }
            if (this.h) {
                long j3 = jArrB[0];
            }
        }
    }

    public final void w(int i, int i2) {
        HashMap[] mapArr = this.e;
        if (mapArr[i].isEmpty() || mapArr[i2].isEmpty()) {
            return;
        }
        au3 au3Var = (au3) mapArr[i].get("ImageLength");
        au3 au3Var2 = (au3) mapArr[i].get("ImageWidth");
        au3 au3Var3 = (au3) mapArr[i2].get("ImageLength");
        au3 au3Var4 = (au3) mapArr[i2].get("ImageWidth");
        if (au3Var == null || au3Var2 == null || au3Var3 == null || au3Var4 == null) {
            return;
        }
        int iE = au3Var.e(this.g);
        int iE2 = au3Var2.e(this.g);
        int iE3 = au3Var3.e(this.g);
        int iE4 = au3Var4.e(this.g);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void x(du3 du3Var, int i) throws IOException {
        au3 au3VarC;
        au3 au3VarC2;
        HashMap[] mapArr = this.e;
        au3 au3Var = (au3) mapArr[i].get("DefaultCropSize");
        au3 au3Var2 = (au3) mapArr[i].get("SensorTopBorder");
        au3 au3Var3 = (au3) mapArr[i].get("SensorLeftBorder");
        au3 au3Var4 = (au3) mapArr[i].get("SensorBottomBorder");
        au3 au3Var5 = (au3) mapArr[i].get("SensorRightBorder");
        if (au3Var != null) {
            int i2 = au3Var.a;
            ByteOrder byteOrder = this.g;
            if (i2 == 5) {
                cu3[] cu3VarArr = (cu3[]) au3Var.g(byteOrder);
                if (cu3VarArr == null || cu3VarArr.length != 2) {
                    Arrays.toString(cu3VarArr);
                    return;
                } else {
                    au3VarC = au3.b(cu3VarArr[0], this.g);
                    au3VarC2 = au3.b(cu3VarArr[1], this.g);
                }
            } else {
                int[] iArr = (int[]) au3Var.g(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    au3VarC = au3.c(iArr[0], this.g);
                    au3VarC2 = au3.c(iArr[1], this.g);
                }
            }
            mapArr[i].put("ImageWidth", au3VarC);
            mapArr[i].put("ImageLength", au3VarC2);
            return;
        }
        if (au3Var2 != null && au3Var3 != null && au3Var4 != null && au3Var5 != null) {
            int iE = au3Var2.e(this.g);
            int iE2 = au3Var4.e(this.g);
            int iE3 = au3Var5.e(this.g);
            int iE4 = au3Var3.e(this.g);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            au3 au3VarC3 = au3.c(iE2 - iE, this.g);
            au3 au3VarC4 = au3.c(iE3 - iE4, this.g);
            mapArr[i].put("ImageLength", au3VarC3);
            mapArr[i].put("ImageWidth", au3VarC4);
            return;
        }
        au3 au3Var6 = (au3) mapArr[i].get("ImageLength");
        au3 au3Var7 = (au3) mapArr[i].get("ImageWidth");
        if (au3Var6 == null || au3Var7 == null) {
            au3 au3Var8 = (au3) mapArr[i].get("JPEGInterchangeFormat");
            au3 au3Var9 = (au3) mapArr[i].get("JPEGInterchangeFormatLength");
            if (au3Var8 == null || au3Var9 == null) {
                return;
            }
            int iE5 = au3Var8.e(this.g);
            int iE6 = au3Var8.e(this.g);
            du3Var.d(iE5);
            byte[] bArr = new byte[iE6];
            du3Var.readFully(bArr);
            e(new zt3(bArr), iE5, i);
        }
    }

    public final void y() {
        w(0, 5);
        w(0, 4);
        w(5, 4);
        HashMap[] mapArr = this.e;
        au3 au3Var = (au3) mapArr[1].get("PixelXDimension");
        au3 au3Var2 = (au3) mapArr[1].get("PixelYDimension");
        if (au3Var != null && au3Var2 != null) {
            mapArr[0].put("ImageWidth", au3Var);
            mapArr[0].put("ImageLength", au3Var2);
        }
        if (mapArr[4].isEmpty() && o(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        o(mapArr[4]);
        u(0, "ThumbnailOrientation", "Orientation");
        u(0, "ThumbnailImageLength", "ImageLength");
        u(0, "ThumbnailImageWidth", "ImageWidth");
        u(5, "ThumbnailOrientation", "Orientation");
        u(5, "ThumbnailImageLength", "ImageLength");
        u(5, "ThumbnailImageWidth", "ImageWidth");
        u(4, "Orientation", "ThumbnailOrientation");
        u(4, "ImageLength", "ThumbnailImageLength");
        u(4, "ImageWidth", "ThumbnailImageWidth");
    }
}
