package p000;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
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
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public final class zh0 {

    /* JADX INFO: renamed from: D */
    public static final String[] f15500D;

    /* JADX INFO: renamed from: E */
    public static final int[] f15501E;

    /* JADX INFO: renamed from: F */
    public static final byte[] f15502F;

    /* JADX INFO: renamed from: G */
    public static final wh0 f15503G;

    /* JADX INFO: renamed from: H */
    public static final wh0[][] f15504H;

    /* JADX INFO: renamed from: I */
    public static final wh0[] f15505I;

    /* JADX INFO: renamed from: J */
    public static final HashMap[] f15506J;

    /* JADX INFO: renamed from: K */
    public static final HashMap[] f15507K;

    /* JADX INFO: renamed from: L */
    public static final HashSet f15508L;

    /* JADX INFO: renamed from: M */
    public static final HashMap f15509M;

    /* JADX INFO: renamed from: N */
    public static final Charset f15510N;

    /* JADX INFO: renamed from: O */
    public static final byte[] f15511O;

    /* JADX INFO: renamed from: P */
    public static final byte[] f15512P;

    /* JADX INFO: renamed from: a */
    public final FileDescriptor f15528a;

    /* JADX INFO: renamed from: b */
    public final AssetManager.AssetInputStream f15529b;

    /* JADX INFO: renamed from: c */
    public int f15530c;

    /* JADX INFO: renamed from: d */
    public final HashMap[] f15531d;

    /* JADX INFO: renamed from: e */
    public final HashSet f15532e;

    /* JADX INFO: renamed from: f */
    public ByteOrder f15533f;

    /* JADX INFO: renamed from: g */
    public boolean f15534g;

    /* JADX INFO: renamed from: h */
    public int f15535h;

    /* JADX INFO: renamed from: i */
    public int f15536i;

    /* JADX INFO: renamed from: j */
    public int f15537j;

    /* JADX INFO: renamed from: k */
    public int f15538k;

    /* JADX INFO: renamed from: l */
    public static final boolean f15513l = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: m */
    public static final List f15514m = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: n */
    public static final List f15515n = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: o */
    public static final int[] f15516o = {8, 8, 8};

    /* JADX INFO: renamed from: p */
    public static final int[] f15517p = {8};

    /* JADX INFO: renamed from: q */
    public static final byte[] f15518q = {-1, -40, -1};

    /* JADX INFO: renamed from: r */
    public static final byte[] f15519r = {102, 116, 121, 112};

    /* JADX INFO: renamed from: s */
    public static final byte[] f15520s = {109, 105, 102, 49};

    /* JADX INFO: renamed from: t */
    public static final byte[] f15521t = {104, 101, 105, 99};

    /* JADX INFO: renamed from: u */
    public static final byte[] f15522u = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: v */
    public static final byte[] f15523v = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: w */
    public static final byte[] f15524w = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: x */
    public static final byte[] f15525x = {101, 88, 73, 102};

    /* JADX INFO: renamed from: y */
    public static final byte[] f15526y = {73, 72, 68, 82};

    /* JADX INFO: renamed from: z */
    public static final byte[] f15527z = {73, 69, 78, 68};

    /* JADX INFO: renamed from: A */
    public static final byte[] f15497A = {82, 73, 70, 70};

    /* JADX INFO: renamed from: B */
    public static final byte[] f15498B = {87, 69, 66, 80};

    /* JADX INFO: renamed from: C */
    public static final byte[] f15499C = {69, 88, 73, 70};

    static {
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        f15500D = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        f15501E = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        f15502F = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        wh0[] wh0VarArr = {new wh0("NewSubfileType", 254, 4), new wh0("SubfileType", 255, 4), new wh0("ImageWidth", 256, 3, 4), new wh0("ImageLength", 257, 3, 4), new wh0("BitsPerSample", 258, 3), new wh0("Compression", 259, 3), new wh0("PhotometricInterpretation", 262, 3), new wh0("ImageDescription", 270, 2), new wh0("Make", 271, 2), new wh0("Model", 272, 2), new wh0("StripOffsets", 273, 3, 4), new wh0("Orientation", 274, 3), new wh0("SamplesPerPixel", 277, 3), new wh0("RowsPerStrip", 278, 3, 4), new wh0("StripByteCounts", 279, 3, 4), new wh0("XResolution", 282, 5), new wh0("YResolution", 283, 5), new wh0("PlanarConfiguration", 284, 3), new wh0("ResolutionUnit", 296, 3), new wh0("TransferFunction", 301, 3), new wh0("Software", 305, 2), new wh0("DateTime", 306, 2), new wh0("Artist", 315, 2), new wh0("WhitePoint", 318, 5), new wh0("PrimaryChromaticities", 319, 5), new wh0("SubIFDPointer", 330, 4), new wh0("JPEGInterchangeFormat", 513, 4), new wh0("JPEGInterchangeFormatLength", 514, 4), new wh0("YCbCrCoefficients", 529, 5), new wh0("YCbCrSubSampling", 530, 3), new wh0("YCbCrPositioning", 531, 3), new wh0("ReferenceBlackWhite", 532, 5), new wh0("Copyright", 33432, 2), new wh0("ExifIFDPointer", 34665, 4), new wh0("GPSInfoIFDPointer", 34853, 4), new wh0("SensorTopBorder", 4, 4), new wh0("SensorLeftBorder", 5, 4), new wh0("SensorBottomBorder", 6, 4), new wh0("SensorRightBorder", 7, 4), new wh0("ISO", 23, 3), new wh0("JpgFromRaw", 46, 7), new wh0("Xmp", 700, 1)};
        wh0[] wh0VarArr2 = {new wh0("ExposureTime", 33434, 5), new wh0("FNumber", 33437, 5), new wh0("ExposureProgram", 34850, 3), new wh0("SpectralSensitivity", 34852, 2), new wh0("PhotographicSensitivity", 34855, 3), new wh0("OECF", 34856, 7), new wh0("SensitivityType", 34864, 3), new wh0("StandardOutputSensitivity", 34865, 4), new wh0("RecommendedExposureIndex", 34866, 4), new wh0("ISOSpeed", 34867, 4), new wh0("ISOSpeedLatitudeyyy", 34868, 4), new wh0("ISOSpeedLatitudezzz", 34869, 4), new wh0("ExifVersion", 36864, 2), new wh0("DateTimeOriginal", 36867, 2), new wh0("DateTimeDigitized", 36868, 2), new wh0("OffsetTime", 36880, 2), new wh0("OffsetTimeOriginal", 36881, 2), new wh0("OffsetTimeDigitized", 36882, 2), new wh0("ComponentsConfiguration", 37121, 7), new wh0("CompressedBitsPerPixel", 37122, 5), new wh0("ShutterSpeedValue", 37377, 10), new wh0("ApertureValue", 37378, 5), new wh0("BrightnessValue", 37379, 10), new wh0("ExposureBiasValue", 37380, 10), new wh0("MaxApertureValue", 37381, 5), new wh0("SubjectDistance", 37382, 5), new wh0("MeteringMode", 37383, 3), new wh0("LightSource", 37384, 3), new wh0("Flash", 37385, 3), new wh0("FocalLength", 37386, 5), new wh0("SubjectArea", 37396, 3), new wh0("MakerNote", 37500, 7), new wh0("UserComment", 37510, 7), new wh0("SubSecTime", 37520, 2), new wh0("SubSecTimeOriginal", 37521, 2), new wh0("SubSecTimeDigitized", 37522, 2), new wh0("FlashpixVersion", 40960, 7), new wh0("ColorSpace", 40961, 3), new wh0("PixelXDimension", 40962, 3, 4), new wh0("PixelYDimension", 40963, 3, 4), new wh0("RelatedSoundFile", 40964, 2), new wh0("InteroperabilityIFDPointer", 40965, 4), new wh0("FlashEnergy", 41483, 5), new wh0("SpatialFrequencyResponse", 41484, 7), new wh0("FocalPlaneXResolution", 41486, 5), new wh0("FocalPlaneYResolution", 41487, 5), new wh0("FocalPlaneResolutionUnit", 41488, 3), new wh0("SubjectLocation", 41492, 3), new wh0("ExposureIndex", 41493, 5), new wh0("SensingMethod", 41495, 3), new wh0("FileSource", 41728, 7), new wh0("SceneType", 41729, 7), new wh0("CFAPattern", 41730, 7), new wh0("CustomRendered", 41985, 3), new wh0("ExposureMode", 41986, 3), new wh0("WhiteBalance", 41987, 3), new wh0("DigitalZoomRatio", 41988, 5), new wh0("FocalLengthIn35mmFilm", 41989, 3), new wh0("SceneCaptureType", 41990, 3), new wh0("GainControl", 41991, 3), new wh0("Contrast", 41992, 3), new wh0("Saturation", 41993, 3), new wh0("Sharpness", 41994, 3), new wh0("DeviceSettingDescription", 41995, 7), new wh0("SubjectDistanceRange", 41996, 3), new wh0("ImageUniqueID", 42016, 2), new wh0("CameraOwnerName", 42032, 2), new wh0("BodySerialNumber", 42033, 2), new wh0("LensSpecification", 42034, 5), new wh0("LensMake", 42035, 2), new wh0("LensModel", 42036, 2), new wh0("Gamma", 42240, 5), new wh0("DNGVersion", 50706, 1), new wh0("DefaultCropSize", 50720, 3, 4)};
        wh0[] wh0VarArr3 = {new wh0("GPSVersionID", 0, 1), new wh0("GPSLatitudeRef", 1, 2), new wh0("GPSLatitude", 2, 5, 10), new wh0("GPSLongitudeRef", 3, 2), new wh0("GPSLongitude", 4, 5, 10), new wh0("GPSAltitudeRef", 5, 1), new wh0("GPSAltitude", 6, 5), new wh0("GPSTimeStamp", 7, 5), new wh0("GPSSatellites", 8, 2), new wh0("GPSStatus", 9, 2), new wh0("GPSMeasureMode", 10, 2), new wh0("GPSDOP", 11, 5), new wh0("GPSSpeedRef", 12, 2), new wh0("GPSSpeed", 13, 5), new wh0("GPSTrackRef", 14, 2), new wh0("GPSTrack", 15, 5), new wh0("GPSImgDirectionRef", 16, 2), new wh0("GPSImgDirection", 17, 5), new wh0("GPSMapDatum", 18, 2), new wh0("GPSDestLatitudeRef", 19, 2), new wh0("GPSDestLatitude", 20, 5), new wh0("GPSDestLongitudeRef", 21, 2), new wh0("GPSDestLongitude", 22, 5), new wh0("GPSDestBearingRef", 23, 2), new wh0("GPSDestBearing", 24, 5), new wh0("GPSDestDistanceRef", 25, 2), new wh0("GPSDestDistance", 26, 5), new wh0("GPSProcessingMethod", 27, 7), new wh0("GPSAreaInformation", 28, 7), new wh0("GPSDateStamp", 29, 2), new wh0("GPSDifferential", 30, 3), new wh0("GPSHPositioningError", 31, 5)};
        wh0[] wh0VarArr4 = {new wh0("InteroperabilityIndex", 1, 2)};
        wh0[] wh0VarArr5 = {new wh0("NewSubfileType", 254, 4), new wh0("SubfileType", 255, 4), new wh0("ThumbnailImageWidth", 256, 3, 4), new wh0("ThumbnailImageLength", 257, 3, 4), new wh0("BitsPerSample", 258, 3), new wh0("Compression", 259, 3), new wh0("PhotometricInterpretation", 262, 3), new wh0("ImageDescription", 270, 2), new wh0("Make", 271, 2), new wh0("Model", 272, 2), new wh0("StripOffsets", 273, 3, 4), new wh0("ThumbnailOrientation", 274, 3), new wh0("SamplesPerPixel", 277, 3), new wh0("RowsPerStrip", 278, 3, 4), new wh0("StripByteCounts", 279, 3, 4), new wh0("XResolution", 282, 5), new wh0("YResolution", 283, 5), new wh0("PlanarConfiguration", 284, 3), new wh0("ResolutionUnit", 296, 3), new wh0("TransferFunction", 301, 3), new wh0("Software", 305, 2), new wh0("DateTime", 306, 2), new wh0("Artist", 315, 2), new wh0("WhitePoint", 318, 5), new wh0("PrimaryChromaticities", 319, 5), new wh0("SubIFDPointer", 330, 4), new wh0("JPEGInterchangeFormat", 513, 4), new wh0("JPEGInterchangeFormatLength", 514, 4), new wh0("YCbCrCoefficients", 529, 5), new wh0("YCbCrSubSampling", 530, 3), new wh0("YCbCrPositioning", 531, 3), new wh0("ReferenceBlackWhite", 532, 5), new wh0("Copyright", 33432, 2), new wh0("ExifIFDPointer", 34665, 4), new wh0("GPSInfoIFDPointer", 34853, 4), new wh0("DNGVersion", 50706, 1), new wh0("DefaultCropSize", 50720, 3, 4)};
        f15503G = new wh0("StripOffsets", 273, 3);
        f15504H = new wh0[][]{wh0VarArr, wh0VarArr2, wh0VarArr3, wh0VarArr4, wh0VarArr5, wh0VarArr, new wh0[]{new wh0("ThumbnailImage", 256, 7), new wh0("CameraSettingsIFDPointer", 8224, 4), new wh0("ImageProcessingIFDPointer", 8256, 4)}, new wh0[]{new wh0("PreviewImageStart", 257, 4), new wh0("PreviewImageLength", 258, 4)}, new wh0[]{new wh0("AspectFrame", 4371, 3)}, new wh0[]{new wh0("ColorSpace", 55, 3)}};
        f15505I = new wh0[]{new wh0("SubIFDPointer", 330, 4), new wh0("ExifIFDPointer", 34665, 4), new wh0("GPSInfoIFDPointer", 34853, 4), new wh0("InteroperabilityIFDPointer", 40965, 4), new wh0("CameraSettingsIFDPointer", 8224, 1), new wh0("ImageProcessingIFDPointer", 8256, 1)};
        f15506J = new HashMap[10];
        f15507K = new HashMap[10];
        f15508L = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f15509M = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f15510N = charsetForName;
        f15511O = "Exif\u0000\u0000".getBytes(charsetForName);
        f15512P = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            wh0[][] wh0VarArr6 = f15504H;
            if (i >= wh0VarArr6.length) {
                HashMap map = f15509M;
                wh0[] wh0VarArr7 = f15505I;
                map.put(Integer.valueOf(wh0VarArr7[0].f13882a), 5);
                map.put(Integer.valueOf(wh0VarArr7[1].f13882a), 1);
                map.put(Integer.valueOf(wh0VarArr7[2].f13882a), 2);
                map.put(Integer.valueOf(wh0VarArr7[3].f13882a), 3);
                map.put(Integer.valueOf(wh0VarArr7[4].f13882a), 7);
                map.put(Integer.valueOf(wh0VarArr7[5].f13882a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f15506J[i] = new HashMap();
            f15507K[i] = new HashMap();
            for (wh0 wh0Var : wh0VarArr6[i]) {
                f15506J[i].put(Integer.valueOf(wh0Var.f13882a), wh0Var);
                f15507K[i].put(wh0Var.f13883b, wh0Var);
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d1 A[Catch: all -> 0x0057, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0057, blocks: (B:12:0x0048, B:14:0x004b, B:21:0x0060, B:27:0x007d, B:29:0x0088, B:37:0x009e, B:32:0x008f, B:35:0x0097, B:36:0x009b, B:38:0x00a8, B:40:0x00b1, B:42:0x00b7, B:44:0x00bd, B:46:0x00c3, B:51:0x00d1), top: B:64:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public zh0(InputStream inputStream) throws Throwable {
        wh0[][] wh0VarArr = f15504H;
        this.f15531d = new HashMap[wh0VarArr.length];
        this.f15532e = new HashSet(wh0VarArr.length);
        this.f15533f = ByteOrder.BIG_ENDIAN;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f15529b = (AssetManager.AssetInputStream) inputStream;
            this.f15528a = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                bi0.m1056c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.f15529b = null;
                this.f15528a = fileInputStream.getFD();
            } catch (Exception unused) {
                this.f15529b = null;
                this.f15528a = null;
            }
        } else {
            this.f15529b = null;
            this.f15528a = null;
        }
        boolean z = f15513l;
        for (int i = 0; i < wh0VarArr.length; i++) {
            try {
                try {
                    this.f15531d[i] = new HashMap();
                } catch (Throwable th) {
                    m9190a();
                    if (z) {
                        m9205p();
                    }
                    throw th;
                }
            } catch (IOException e) {
                e = e;
                if (z) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m9190a();
                if (!z) {
                    return;
                }
            } catch (UnsupportedOperationException e2) {
                e = e2;
                if (z) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m9190a();
                if (!z) {
                    return;
                }
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int iM9195f = m9195f(bufferedInputStream);
        this.f15530c = iM9195f;
        if (iM9195f == 4 || iM9195f == 9 || iM9195f == 13 || iM9195f == 14) {
            uh0 uh0Var = new uh0(bufferedInputStream);
            int i2 = this.f15530c;
            if (i2 == 4) {
                m9194e(uh0Var, 0, 0);
            } else if (i2 == 13) {
                m9197h(uh0Var);
            } else if (i2 == 9) {
                m9198i(uh0Var);
            } else if (i2 == 14) {
                m9201l(uh0Var);
            }
        } else {
            yh0 yh0Var = new yh0(bufferedInputStream);
            int i3 = this.f15530c;
            if (i3 == 12) {
                m9193d(yh0Var);
            } else if (i3 == 7) {
                m9196g(yh0Var);
            } else if (i3 == 10) {
                m9200k(yh0Var);
            } else {
                m9199j(yh0Var);
            }
            yh0Var.m8863g(this.f15535h);
            m9209u(yh0Var);
        }
        m9190a();
        if (!z) {
            return;
        }
        m9205p();
    }

    /* JADX INFO: renamed from: q */
    public static ByteOrder m9189q(uh0 uh0Var) throws IOException {
        short s = uh0Var.readShort();
        if (s == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        qm0.m6799j(Integer.toHexString(s), "Invalid byte order: ");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m9190a() {
        String strM9191b = m9191b("DateTimeOriginal");
        HashMap[] mapArr = this.f15531d;
        if (strM9191b != null && m9191b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strM9191b.concat("\u0000").getBytes(f15510N);
            map.put("DateTime", new vh0(bytes, 2, bytes.length));
        }
        if (m9191b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", vh0.m7988a(0L, this.f15533f));
        }
        if (m9191b("ImageLength") == null) {
            mapArr[0].put("ImageLength", vh0.m7988a(0L, this.f15533f));
        }
        if (m9191b("Orientation") == null) {
            mapArr[0].put("Orientation", vh0.m7988a(0L, this.f15533f));
        }
        if (m9191b("LightSource") == null) {
            mapArr[1].put("LightSource", vh0.m7988a(0L, this.f15533f));
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m9191b(String str) {
        vh0 vh0VarM9192c = m9192c(str);
        if (vh0VarM9192c != null) {
            int i = vh0VarM9192c.f13378a;
            if (!f15508L.contains(str)) {
                return vh0VarM9192c.m7993f(this.f15533f);
            }
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                xh0[] xh0VarArr = (xh0[]) vh0VarM9192c.m7994g(this.f15533f);
                if (xh0VarArr == null || xh0VarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(xh0VarArr));
                    return null;
                }
                xh0 xh0Var = xh0VarArr[0];
                Integer numValueOf = Integer.valueOf((int) (xh0Var.f14413a / xh0Var.f14414b));
                xh0 xh0Var2 = xh0VarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (xh0Var2.f14413a / xh0Var2.f14414b));
                xh0 xh0Var3 = xh0VarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (xh0Var3.f14413a / xh0Var3.f14414b)));
            }
            try {
                return Double.toString(vh0VarM9192c.m7991d(this.f15533f));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final vh0 m9192c(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < f15504H.length; i++) {
            vh0 vh0Var = (vh0) this.f15531d[i].get(str);
            if (vh0Var != null) {
                return vh0Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m9193d(yh0 yh0Var) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                ci0.m1395a(mediaMetadataRetriever, new th0(yh0Var));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f15531d;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", vh0.m7990c(Integer.parseInt(strExtractMetadata), this.f15533f));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", vh0.m7990c(Integer.parseInt(strExtractMetadata2), this.f15533f));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = i2 != 270 ? 1 : 8;
                    } else {
                        i = 3;
                    }
                    mapArr[0].put("Orientation", vh0.m7990c(i, this.f15533f));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    yh0Var.m8863g(i3);
                    byte[] bArr = new byte[6];
                    if (yh0Var.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, f15511O)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    if (yh0Var.read(bArr2) != i6) {
                        throw new IOException("Can't read exif");
                    }
                    this.f15535h = i5;
                    m9206r(bArr2, 0);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x006b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0103 A[LOOP:2: B:69:0x00f9->B:74:0x0103, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0115  */
    /* JADX WARN: Code duplicated, block: B:82:0x014a A[LOOP:0: B:10:0x0024->B:82:0x014a, LOOP_END] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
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
    /* JADX INFO: renamed from: e */
    public final void m9194e(p000.uh0 r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.zh0.m9194e(uh0, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0137 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x013a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0141  */
    /* JADX WARN: Code duplicated, block: B:115:0x014e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0155 A[LOOP:3: B:113:0x0149->B:118:0x0155, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x015f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0169 A[LOOP:4: B:120:0x015a->B:125:0x0169, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x016f A[LOOP:2: B:108:0x013c->B:128:0x016f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0168 A[EDGE_INSN: B:160:0x0168->B:124:0x0168 BREAK  A[LOOP:3: B:113:0x0149->B:118:0x0155], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0168 A[EDGE_INSN: B:162:0x0168->B:124:0x0168 BREAK  A[LOOP:3: B:113:0x0149->B:118:0x0155], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x011c  */
    /* JADX INFO: renamed from: f */
    public final int m9195f(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        uh0 uh0Var;
        uh0 uh0Var2;
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        int i5;
        byte[] bArr2;
        int i6;
        byte[] bArr3;
        uh0 uh0Var3;
        short s;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i7 = 0;
        while (true) {
            byte[] bArr5 = f15518q;
            if (i7 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i7] != bArr5[i7]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i8 = 0; i8 < bytes.length; i8++) {
                    if (bArr4[i8] != bytes[i8]) {
                        uh0 uh0Var4 = null;
                        try {
                            try {
                                try {
                                    uh0Var = new uh0(bArr4);
                                    try {
                                        try {
                                            long j2 = uh0Var.readInt();
                                            byte[] bArr6 = new byte[4];
                                            uh0Var.read(bArr6);
                                            if (Arrays.equals(bArr6, f15519r)) {
                                                if (j2 == 1) {
                                                    j2 = uh0Var.readLong();
                                                    j = 16;
                                                    if (j2 < 16) {
                                                    }
                                                } else {
                                                    j = 8;
                                                }
                                                if (j2 > 5000) {
                                                    j2 = 5000;
                                                }
                                                long j3 = j2 - j;
                                                if (j3 >= 8) {
                                                    byte[] bArr7 = new byte[4];
                                                    long j4 = 0;
                                                    boolean z = false;
                                                    boolean z2 = false;
                                                    while (true) {
                                                        if (j4 >= j3 / 4) {
                                                            i = 0;
                                                            break;
                                                        }
                                                        i = 0;
                                                        try {
                                                            if (uh0Var.read(bArr7) != 4) {
                                                                break;
                                                            }
                                                            if (j4 != 1) {
                                                                if (Arrays.equals(bArr7, f15520s)) {
                                                                    z = true;
                                                                } else if (Arrays.equals(bArr7, f15521t)) {
                                                                    z2 = true;
                                                                }
                                                                if (z && z2) {
                                                                    uh0Var.close();
                                                                    return 12;
                                                                }
                                                            }
                                                            j4++;
                                                        } catch (Exception unused) {
                                                            if (uh0Var != null) {
                                                                break;
                                                            }
                                                            uh0Var2 = new uh0(bArr4);
                                                            ByteOrder byteOrderM9189q = m9189q(uh0Var2);
                                                            this.f15533f = byteOrderM9189q;
                                                            uh0Var2.f12801b = byteOrderM9189q;
                                                            s = uh0Var2.readShort();
                                                            if (s != 20306) {
                                                                i2 = 1;
                                                            } else {
                                                                i2 = 1;
                                                            }
                                                            uh0Var2.close();
                                                            if (i2 != 0) {
                                                                return 7;
                                                            }
                                                            try {
                                                                uh0Var3 = new uh0(bArr4);
                                                                try {
                                                                    ByteOrder byteOrderM9189q2 = m9189q(uh0Var3);
                                                                    this.f15533f = byteOrderM9189q2;
                                                                    uh0Var3.f12801b = byteOrderM9189q2;
                                                                    i3 = uh0Var3.readShort() != 85 ? i : 1;
                                                                    uh0Var3.close();
                                                                } catch (Exception unused2) {
                                                                    uh0Var4 = uh0Var3;
                                                                    if (uh0Var4 != null) {
                                                                        uh0Var4.close();
                                                                    }
                                                                    i3 = i;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    uh0Var4 = uh0Var3;
                                                                    if (uh0Var4 != null) {
                                                                        uh0Var4.close();
                                                                    }
                                                                    throw th;
                                                                }
                                                            } catch (Exception unused3) {
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                            }
                                                            if (i3 != 0) {
                                                                return 10;
                                                            }
                                                            i4 = i;
                                                            while (true) {
                                                                bArr = f15524w;
                                                                if (i4 >= bArr.length) {
                                                                    return 13;
                                                                }
                                                                if (bArr4[i4] != bArr[i4]) {
                                                                    i5 = i;
                                                                    while (true) {
                                                                        bArr2 = f15497A;
                                                                        if (i5 >= bArr2.length) {
                                                                            i6 = i;
                                                                            while (true) {
                                                                                bArr3 = f15498B;
                                                                                if (i6 >= bArr3.length) {
                                                                                    return 14;
                                                                                }
                                                                                if (bArr4[bArr2.length + i6 + 4] != bArr3[i6]) {
                                                                                    break;
                                                                                }
                                                                                i6++;
                                                                            }
                                                                        } else {
                                                                            if (bArr4[i5] != bArr2[i5]) {
                                                                                break;
                                                                            }
                                                                            i5++;
                                                                        }
                                                                    }
                                                                    return i;
                                                                }
                                                                i4++;
                                                            }
                                                        }
                                                    }
                                                    uh0Var.close();
                                                    uh0Var2 = new uh0(bArr4);
                                                    ByteOrder byteOrderM9189q3 = m9189q(uh0Var2);
                                                    this.f15533f = byteOrderM9189q3;
                                                    uh0Var2.f12801b = byteOrderM9189q3;
                                                    s = uh0Var2.readShort();
                                                    if (s != 20306 || s == 21330) {
                                                        i2 = 1;
                                                    } else {
                                                        i2 = i;
                                                    }
                                                    uh0Var2.close();
                                                    if (i2 != 0) {
                                                        return 7;
                                                    }
                                                    uh0Var3 = new uh0(bArr4);
                                                    ByteOrder byteOrderM9189q4 = m9189q(uh0Var3);
                                                    this.f15533f = byteOrderM9189q4;
                                                    uh0Var3.f12801b = byteOrderM9189q4;
                                                    if (uh0Var3.readShort() != 85) {
                                                    }
                                                    uh0Var3.close();
                                                    if (i3 != 0) {
                                                        return 10;
                                                    }
                                                    i4 = i;
                                                    while (true) {
                                                        bArr = f15524w;
                                                        if (i4 >= bArr.length) {
                                                            return 13;
                                                        }
                                                        if (bArr4[i4] != bArr[i4]) {
                                                            i5 = i;
                                                            while (true) {
                                                                bArr2 = f15497A;
                                                                if (i5 >= bArr2.length) {
                                                                    i6 = i;
                                                                    while (true) {
                                                                        bArr3 = f15498B;
                                                                        if (i6 >= bArr3.length) {
                                                                            return 14;
                                                                        }
                                                                        if (bArr4[bArr2.length + i6 + 4] != bArr3[i6]) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i6++;
                                                                    }
                                                                } else {
                                                                    if (bArr4[i5] != bArr2[i5]) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i5++;
                                                                }
                                                            }
                                                            return i;
                                                        }
                                                        i4++;
                                                    }
                                                }
                                            }
                                            uh0Var.close();
                                            i = 0;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            uh0Var4 = uh0Var;
                                            if (uh0Var4 != null) {
                                                uh0Var4.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception unused4) {
                                        i = 0;
                                    }
                                } catch (Exception unused5) {
                                    i = 0;
                                    uh0Var = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                                ByteOrder byteOrderM9189q5 = m9189q(uh0Var2);
                                this.f15533f = byteOrderM9189q5;
                                uh0Var2.f12801b = byteOrderM9189q5;
                                s = uh0Var2.readShort();
                                if (s != 20306) {
                                    i2 = 1;
                                } else {
                                    i2 = 1;
                                }
                                uh0Var2.close();
                            } catch (Exception unused6) {
                                if (uh0Var2 != null) {
                                    uh0Var2.close();
                                }
                                i2 = i;
                            } catch (Throwable th5) {
                                th = th5;
                                uh0Var4 = uh0Var2;
                                if (uh0Var4 != null) {
                                    uh0Var4.close();
                                }
                                throw th;
                            }
                            uh0Var2 = new uh0(bArr4);
                        } catch (Exception unused7) {
                            uh0Var2 = null;
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i2 != 0) {
                            return 7;
                        }
                        uh0Var3 = new uh0(bArr4);
                        ByteOrder byteOrderM9189q6 = m9189q(uh0Var3);
                        this.f15533f = byteOrderM9189q6;
                        uh0Var3.f12801b = byteOrderM9189q6;
                        if (uh0Var3.readShort() != 85) {
                        }
                        uh0Var3.close();
                        if (i3 != 0) {
                            return 10;
                        }
                        i4 = i;
                        while (true) {
                            bArr = f15524w;
                            if (i4 >= bArr.length) {
                                return 13;
                            }
                            if (bArr4[i4] != bArr[i4]) {
                                i5 = i;
                                while (true) {
                                    bArr2 = f15497A;
                                    if (i5 >= bArr2.length) {
                                        i6 = i;
                                        while (true) {
                                            bArr3 = f15498B;
                                            if (i6 >= bArr3.length) {
                                                return 14;
                                            }
                                            if (bArr4[bArr2.length + i6 + 4] != bArr3[i6]) {
                                                break;
                                                break;
                                            }
                                            i6++;
                                        }
                                    } else {
                                        if (bArr4[i5] != bArr2[i5]) {
                                            break;
                                            break;
                                        }
                                        i5++;
                                    }
                                }
                                return i;
                            }
                            i4++;
                        }
                    }
                }
                return 9;
            }
            i7++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m9196g(yh0 yh0Var) throws Throwable {
        int i;
        int i2;
        m9199j(yh0Var);
        HashMap[] mapArr = this.f15531d;
        vh0 vh0Var = (vh0) mapArr[1].get("MakerNote");
        if (vh0Var != null) {
            yh0 yh0Var2 = new yh0(vh0Var.f13381d);
            yh0Var2.f12801b = this.f15533f;
            byte[] bArr = f15522u;
            byte[] bArr2 = new byte[bArr.length];
            yh0Var2.readFully(bArr2);
            yh0Var2.m8863g(0L);
            byte[] bArr3 = f15523v;
            byte[] bArr4 = new byte[bArr3.length];
            yh0Var2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                yh0Var2.m8863g(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                yh0Var2.m8863g(12L);
            }
            m9207s(yh0Var2, 6);
            vh0 vh0Var2 = (vh0) mapArr[7].get("PreviewImageStart");
            vh0 vh0Var3 = (vh0) mapArr[7].get("PreviewImageLength");
            if (vh0Var2 != null && vh0Var3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", vh0Var2);
                mapArr[5].put("JPEGInterchangeFormatLength", vh0Var3);
            }
            vh0 vh0Var4 = (vh0) mapArr[8].get("AspectFrame");
            if (vh0Var4 != null) {
                int[] iArr = (int[]) vh0Var4.m7994g(this.f15533f);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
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
                vh0 vh0VarM7990c = vh0.m7990c(i5, this.f15533f);
                vh0 vh0VarM7990c2 = vh0.m7990c(i6, this.f15533f);
                mapArr[0].put("ImageWidth", vh0VarM7990c);
                mapArr[0].put("ImageLength", vh0VarM7990c2);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m9197h(uh0 uh0Var) throws Throwable {
        if (f15513l) {
            Objects.toString(uh0Var);
        }
        uh0Var.f12801b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f15524w;
        uh0Var.m7712f(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = uh0Var.readInt();
                byte[] bArr2 = new byte[4];
                if (uh0Var.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, f15526y)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f15527z)) {
                    return;
                }
                if (Arrays.equals(bArr2, f15525x)) {
                    byte[] bArr3 = new byte[i];
                    if (uh0Var.read(bArr3) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + ho3.m3797a(bArr2));
                    }
                    int i3 = uh0Var.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.f15535h = i2;
                        m9206r(bArr3, 0);
                        m9212x();
                        m9209u(new uh0(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                uh0Var.m7712f(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                qm0.m6795e("Encountered corrupt PNG file.");
                return;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m9198i(uh0 uh0Var) throws Throwable {
        if (f15513l) {
            Objects.toString(uh0Var);
        }
        uh0Var.m7712f(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        uh0Var.read(bArr);
        uh0Var.read(bArr2);
        uh0Var.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        uh0Var.m7712f(i - uh0Var.f12802c);
        uh0Var.read(bArr4);
        m9194e(new uh0(bArr4), i, 5);
        uh0Var.m7712f(i3 - uh0Var.f12802c);
        uh0Var.f12801b = ByteOrder.BIG_ENDIAN;
        int i4 = uh0Var.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = uh0Var.readUnsignedShort();
            int unsignedShort2 = uh0Var.readUnsignedShort();
            if (unsignedShort == f15503G.f13882a) {
                short s = uh0Var.readShort();
                short s2 = uh0Var.readShort();
                vh0 vh0VarM7990c = vh0.m7990c(s, this.f15533f);
                vh0 vh0VarM7990c2 = vh0.m7990c(s2, this.f15533f);
                HashMap[] mapArr = this.f15531d;
                mapArr[0].put("ImageLength", vh0VarM7990c);
                mapArr[0].put("ImageWidth", vh0VarM7990c2);
                return;
            }
            uh0Var.m7712f(unsignedShort2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m9199j(yh0 yh0Var) throws Throwable {
        m9204o(yh0Var);
        m9207s(yh0Var, 0);
        m9211w(yh0Var, 0);
        m9211w(yh0Var, 5);
        m9211w(yh0Var, 4);
        m9212x();
        if (this.f15530c == 8) {
            HashMap[] mapArr = this.f15531d;
            vh0 vh0Var = (vh0) mapArr[1].get("MakerNote");
            if (vh0Var != null) {
                yh0 yh0Var2 = new yh0(vh0Var.f13381d);
                yh0Var2.f12801b = this.f15533f;
                yh0Var2.m7712f(6);
                m9207s(yh0Var2, 9);
                vh0 vh0Var2 = (vh0) mapArr[9].get("ColorSpace");
                if (vh0Var2 != null) {
                    mapArr[1].put("ColorSpace", vh0Var2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m9200k(yh0 yh0Var) throws Throwable {
        if (f15513l) {
            Objects.toString(yh0Var);
        }
        m9199j(yh0Var);
        HashMap[] mapArr = this.f15531d;
        vh0 vh0Var = (vh0) mapArr[0].get("JpgFromRaw");
        if (vh0Var != null) {
            m9194e(new uh0(vh0Var.f13381d), (int) vh0Var.f13380c, 5);
        }
        vh0 vh0Var2 = (vh0) mapArr[0].get("ISO");
        vh0 vh0Var3 = (vh0) mapArr[1].get("PhotographicSensitivity");
        if (vh0Var2 == null || vh0Var3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", vh0Var2);
    }

    /* JADX INFO: renamed from: l */
    public final void m9201l(uh0 uh0Var) throws Throwable {
        if (f15513l) {
            Objects.toString(uh0Var);
        }
        uh0Var.f12801b = ByteOrder.LITTLE_ENDIAN;
        uh0Var.m7712f(f15497A.length);
        int i = uh0Var.readInt() + 8;
        byte[] bArr = f15498B;
        uh0Var.m7712f(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (uh0Var.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = uh0Var.readInt();
                int i3 = length + 8;
                if (Arrays.equals(f15499C, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    if (uh0Var.read(bArr3) == i2) {
                        this.f15535h = i3;
                        m9206r(bArr3, 0);
                        m9209u(new uh0(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + ho3.m3797a(bArr2));
                    }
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
                uh0Var.m7712f(i2);
            } catch (EOFException unused) {
                qm0.m6795e("Encountered corrupt WebP file.");
                return;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m9202m(uh0 uh0Var, HashMap map) throws Throwable {
        vh0 vh0Var = (vh0) map.get("JPEGInterchangeFormat");
        vh0 vh0Var2 = (vh0) map.get("JPEGInterchangeFormatLength");
        if (vh0Var == null || vh0Var2 == null) {
            return;
        }
        int iM7992e = vh0Var.m7992e(this.f15533f);
        int iM7992e2 = vh0Var2.m7992e(this.f15533f);
        if (this.f15530c == 7) {
            iM7992e += this.f15536i;
        }
        if (iM7992e <= 0 || iM7992e2 <= 0 || this.f15529b != null || this.f15528a != null) {
            return;
        }
        uh0Var.skip(iM7992e);
        uh0Var.read(new byte[iM7992e2]);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m9203n(HashMap map) {
        vh0 vh0Var = (vh0) map.get("ImageLength");
        vh0 vh0Var2 = (vh0) map.get("ImageWidth");
        if (vh0Var == null || vh0Var2 == null) {
            return false;
        }
        return vh0Var.m7992e(this.f15533f) <= 512 && vh0Var2.m7992e(this.f15533f) <= 512;
    }

    /* JADX INFO: renamed from: o */
    public final void m9204o(yh0 yh0Var) throws IOException {
        ByteOrder byteOrderM9189q = m9189q(yh0Var);
        this.f15533f = byteOrderM9189q;
        yh0Var.f12801b = byteOrderM9189q;
        int unsignedShort = yh0Var.readUnsignedShort();
        int i = this.f15530c;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            qm0.m6799j(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i2 = yh0Var.readInt();
        if (i2 < 8) {
            qm0.m6795e(hl0.m3740e(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            yh0Var.m7712f(i3);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m9205p() throws Throwable {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.f15531d;
            if (i >= mapArr.length) {
                return;
            }
            mapArr[i].size();
            for (Map.Entry entry : mapArr[i].entrySet()) {
                vh0 vh0Var = (vh0) entry.getValue();
                vh0Var.toString();
                vh0Var.m7993f(this.f15533f);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m9206r(byte[] bArr, int i) throws IOException {
        yh0 yh0Var = new yh0(bArr);
        m9204o(yh0Var);
        m9207s(yh0Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    /* JADX INFO: renamed from: s */
    public final void m9207s(yh0 yh0Var, int i) throws IOException {
        boolean z;
        HashMap[] mapArr;
        HashMap[] mapArr2;
        wh0 wh0Var;
        long j;
        int i2;
        boolean z2;
        HashMap[] mapArr3;
        wh0 wh0Var2;
        int unsignedShort;
        long j2;
        Integer numValueOf = Integer.valueOf(yh0Var.f12802c);
        HashSet hashSet = this.f15532e;
        hashSet.add(numValueOf);
        short s = yh0Var.readShort();
        if (s <= 0) {
            return;
        }
        short s2 = 0;
        while (true) {
            z = f15513l;
            mapArr = this.f15531d;
            if (s2 >= s) {
                break;
            }
            int unsignedShort2 = yh0Var.readUnsignedShort();
            int unsignedShort3 = yh0Var.readUnsignedShort();
            int i3 = yh0Var.readInt();
            short s3 = s2;
            long j3 = ((long) yh0Var.f12802c) + 4;
            wh0 wh0Var3 = (wh0) f15506J[i].get(Integer.valueOf(unsignedShort2));
            if (z) {
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), wh0Var3 != null ? wh0Var3.f13883b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i3));
            }
            if (wh0Var3 != null && unsignedShort3 > 0) {
                int[] iArr = f15501E;
                if (unsignedShort3 < iArr.length) {
                    int i4 = wh0Var3.f13884c;
                    if (i4 == 7 || unsignedShort3 == 7 || i4 == unsignedShort3 || (i2 = wh0Var3.f13885d) == unsignedShort3 || (((i4 == 4 || i2 == 4) && unsignedShort3 == 3) || (((i4 == 9 || i2 == 9) && unsignedShort3 == 8) || ((i4 == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                        if (unsignedShort3 == 7) {
                            unsignedShort3 = i4;
                        }
                        mapArr2 = mapArr;
                        wh0Var = wh0Var3;
                        j = ((long) i3) * ((long) iArr[unsignedShort3]);
                        z2 = j >= 0 && j <= 2147483647L;
                    } else {
                        if (z != 0) {
                            String str = f15500D[unsignedShort3];
                        }
                        wh0Var = wh0Var3;
                        mapArr2 = mapArr;
                        j = 0;
                    }
                } else {
                    wh0Var = wh0Var3;
                    mapArr2 = mapArr;
                    j = 0;
                }
            } else {
                wh0Var = wh0Var3;
                mapArr2 = mapArr;
                j = 0;
            }
            if (z2) {
                if (j > 4) {
                    int i5 = yh0Var.readInt();
                    if (this.f15530c == 7) {
                        mapArr3 = mapArr2;
                        wh0Var2 = wh0Var;
                        if ("MakerNote".equals(wh0Var2.f13883b)) {
                            this.f15536i = i5;
                        } else {
                            if (i == 6 && "ThumbnailImage".equals(wh0Var2.f13883b)) {
                                this.f15537j = i5;
                                this.f15538k = i3;
                                vh0 vh0VarM7990c = vh0.m7990c(6, this.f15533f);
                                unsignedShort2 = unsignedShort2;
                                vh0 vh0VarM7988a = vh0.m7988a(this.f15537j, this.f15533f);
                                vh0 vh0VarM7988a2 = vh0.m7988a(this.f15538k, this.f15533f);
                                mapArr3[4].put("Compression", vh0VarM7990c);
                                mapArr3[4].put("JPEGInterchangeFormat", vh0VarM7988a);
                                mapArr3[4].put("JPEGInterchangeFormatLength", vh0VarM7988a2);
                            }
                            yh0Var.m8863g(i5);
                        }
                    } else {
                        mapArr3 = mapArr2;
                        wh0Var2 = wh0Var;
                    }
                    yh0Var.m8863g(i5);
                } else {
                    mapArr3 = mapArr2;
                    unsignedShort2 = unsignedShort2;
                    wh0Var2 = wh0Var;
                    i3 = i3;
                }
                Integer num = (Integer) f15509M.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j2 = ((long) yh0Var.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            unsignedShort = yh0Var.readShort();
                        } else if (unsignedShort3 == 9 || unsignedShort3 == 13) {
                            unsignedShort = yh0Var.readInt();
                        } else {
                            j2 = -1;
                        }
                        if (z) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(j2), wh0Var2.f13883b);
                        }
                        if (j2 > 0 && !hashSet.contains(Integer.valueOf((int) j2))) {
                            yh0Var.m8863g(j2);
                            m9207s(yh0Var, num.intValue());
                        }
                        yh0Var.m8863g(j3);
                    } else {
                        unsignedShort = yh0Var.readUnsignedShort();
                    }
                    j2 = unsignedShort;
                    if (z) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(j2), wh0Var2.f13883b);
                    }
                    if (j2 > 0) {
                        yh0Var.m8863g(j2);
                        m9207s(yh0Var, num.intValue());
                    }
                    yh0Var.m8863g(j3);
                } else {
                    int i6 = yh0Var.f12802c + this.f15535h;
                    byte[] bArr = new byte[(int) j];
                    yh0Var.readFully(bArr);
                    vh0 vh0Var = new vh0(i6, bArr, unsignedShort3, i3);
                    HashMap map = mapArr3[i];
                    String str2 = wh0Var2.f13883b;
                    map.put(str2, vh0Var);
                    if ("DNGVersion".equals(str2)) {
                        this.f15530c = 3;
                    }
                    if ((("Make".equals(str2) || "Model".equals(str2)) && vh0Var.m7993f(this.f15533f).contains("PENTAX")) || ("Compression".equals(str2) && vh0Var.m7992e(this.f15533f) == 65535)) {
                        this.f15530c = 8;
                    }
                    if (yh0Var.f12802c != j3) {
                        yh0Var.m8863g(j3);
                    }
                }
            } else {
                yh0Var.m8863g(j3);
            }
            s2 = (short) (s3 + 1);
            s = s;
        }
        int i7 = yh0Var.readInt();
        if (z) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i7));
        }
        long j4 = i7;
        if (j4 <= 0 || hashSet.contains(Integer.valueOf(i7))) {
            return;
        }
        yh0Var.m8863g(j4);
        if (mapArr[4].isEmpty()) {
            m9207s(yh0Var, 4);
        } else if (mapArr[5].isEmpty()) {
            m9207s(yh0Var, 5);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m9208t(String str, int i, String str2) {
        HashMap[] mapArr = this.f15531d;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, map.get(str));
        mapArr[i].remove(str);
    }

    /* JADX INFO: renamed from: u */
    public final void m9209u(uh0 uh0Var) throws Throwable {
        vh0 vh0Var;
        HashMap map = this.f15531d[4];
        vh0 vh0Var2 = (vh0) map.get("Compression");
        if (vh0Var2 == null) {
            m9202m(uh0Var, map);
            return;
        }
        int iM7992e = vh0Var2.m7992e(this.f15533f);
        if (iM7992e != 1) {
            if (iM7992e == 6) {
                m9202m(uh0Var, map);
                return;
            } else if (iM7992e != 7) {
                return;
            }
        }
        vh0 vh0Var3 = (vh0) map.get("BitsPerSample");
        if (vh0Var3 != null) {
            int[] iArr = (int[]) vh0Var3.m7994g(this.f15533f);
            int[] iArr2 = f15516o;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.f15530c != 3 || (vh0Var = (vh0) map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iM7992e2 = vh0Var.m7992e(this.f15533f);
                if ((iM7992e2 != 1 || !Arrays.equals(iArr, f15517p)) && (iM7992e2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            vh0 vh0Var4 = (vh0) map.get("StripOffsets");
            vh0 vh0Var5 = (vh0) map.get("StripByteCounts");
            if (vh0Var4 == null || vh0Var5 == null) {
                return;
            }
            long[] jArrM3800d = ho3.m3800d(vh0Var4.m7994g(this.f15533f));
            long[] jArrM3800d2 = ho3.m3800d(vh0Var5.m7994g(this.f15533f));
            if (jArrM3800d == null || jArrM3800d.length == 0) {
                Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                return;
            }
            if (jArrM3800d2 == null || jArrM3800d2.length == 0) {
                Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                return;
            }
            if (jArrM3800d.length != jArrM3800d2.length) {
                Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                return;
            }
            long j = 0;
            for (long j2 : jArrM3800d2) {
                j += j2;
            }
            byte[] bArr = new byte[(int) j];
            this.f15534g = true;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < jArrM3800d.length; i3++) {
                int i4 = (int) jArrM3800d[i3];
                int i5 = (int) jArrM3800d2[i3];
                if (i3 < jArrM3800d.length - 1 && i4 + i5 != jArrM3800d[i3 + 1]) {
                    this.f15534g = false;
                }
                int i6 = i4 - i;
                if (i6 < 0) {
                    return;
                }
                long j3 = i6;
                if (uh0Var.skip(j3) != j3) {
                    return;
                }
                int i7 = i + i6;
                byte[] bArr2 = new byte[i5];
                if (uh0Var.read(bArr2) != i5) {
                    return;
                }
                i = i7 + i5;
                System.arraycopy(bArr2, 0, bArr, i2, i5);
                i2 += i5;
            }
            if (this.f15534g) {
                long j4 = jArrM3800d[0];
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m9210v(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.f15531d;
        if (mapArr[i].isEmpty() || mapArr[i2].isEmpty()) {
            return;
        }
        vh0 vh0Var = (vh0) mapArr[i].get("ImageLength");
        vh0 vh0Var2 = (vh0) mapArr[i].get("ImageWidth");
        vh0 vh0Var3 = (vh0) mapArr[i2].get("ImageLength");
        vh0 vh0Var4 = (vh0) mapArr[i2].get("ImageWidth");
        if (vh0Var == null || vh0Var2 == null || vh0Var3 == null || vh0Var4 == null) {
            return;
        }
        int iM7992e = vh0Var.m7992e(this.f15533f);
        int iM7992e2 = vh0Var2.m7992e(this.f15533f);
        int iM7992e3 = vh0Var3.m7992e(this.f15533f);
        int iM7992e4 = vh0Var4.m7992e(this.f15533f);
        if (iM7992e >= iM7992e3 || iM7992e2 >= iM7992e4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    /* JADX INFO: renamed from: w */
    public final void m9211w(yh0 yh0Var, int i) throws Throwable {
        vh0 vh0VarM7990c;
        vh0 vh0VarM7990c2;
        HashMap[] mapArr = this.f15531d;
        vh0 vh0Var = (vh0) mapArr[i].get("DefaultCropSize");
        vh0 vh0Var2 = (vh0) mapArr[i].get("SensorTopBorder");
        vh0 vh0Var3 = (vh0) mapArr[i].get("SensorLeftBorder");
        vh0 vh0Var4 = (vh0) mapArr[i].get("SensorBottomBorder");
        vh0 vh0Var5 = (vh0) mapArr[i].get("SensorRightBorder");
        if (vh0Var != null) {
            int i2 = vh0Var.f13378a;
            ByteOrder byteOrder = this.f15533f;
            if (i2 == 5) {
                xh0[] xh0VarArr = (xh0[]) vh0Var.m7994g(byteOrder);
                if (xh0VarArr == null || xh0VarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(xh0VarArr));
                    return;
                }
                vh0VarM7990c = vh0.m7989b(xh0VarArr[0], this.f15533f);
                vh0VarM7990c2 = vh0.m7989b(xh0VarArr[1], this.f15533f);
            } else {
                int[] iArr = (int[]) vh0Var.m7994g(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                vh0VarM7990c = vh0.m7990c(iArr[0], this.f15533f);
                vh0VarM7990c2 = vh0.m7990c(iArr[1], this.f15533f);
            }
            mapArr[i].put("ImageWidth", vh0VarM7990c);
            mapArr[i].put("ImageLength", vh0VarM7990c2);
            return;
        }
        if (vh0Var2 != null && vh0Var3 != null && vh0Var4 != null && vh0Var5 != null) {
            int iM7992e = vh0Var2.m7992e(this.f15533f);
            int iM7992e2 = vh0Var4.m7992e(this.f15533f);
            int iM7992e3 = vh0Var5.m7992e(this.f15533f);
            int iM7992e4 = vh0Var3.m7992e(this.f15533f);
            if (iM7992e2 <= iM7992e || iM7992e3 <= iM7992e4) {
                return;
            }
            vh0 vh0VarM7990c3 = vh0.m7990c(iM7992e2 - iM7992e, this.f15533f);
            vh0 vh0VarM7990c4 = vh0.m7990c(iM7992e3 - iM7992e4, this.f15533f);
            mapArr[i].put("ImageLength", vh0VarM7990c3);
            mapArr[i].put("ImageWidth", vh0VarM7990c4);
            return;
        }
        vh0 vh0Var6 = (vh0) mapArr[i].get("ImageLength");
        vh0 vh0Var7 = (vh0) mapArr[i].get("ImageWidth");
        if (vh0Var6 == null || vh0Var7 == null) {
            vh0 vh0Var8 = (vh0) mapArr[i].get("JPEGInterchangeFormat");
            vh0 vh0Var9 = (vh0) mapArr[i].get("JPEGInterchangeFormatLength");
            if (vh0Var8 == null || vh0Var9 == null) {
                return;
            }
            int iM7992e5 = vh0Var8.m7992e(this.f15533f);
            int iM7992e6 = vh0Var8.m7992e(this.f15533f);
            yh0Var.m8863g(iM7992e5);
            byte[] bArr = new byte[iM7992e6];
            yh0Var.read(bArr);
            m9194e(new uh0(bArr), iM7992e5, i);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m9212x() throws Throwable {
        m9210v(0, 5);
        m9210v(0, 4);
        m9210v(5, 4);
        HashMap[] mapArr = this.f15531d;
        vh0 vh0Var = (vh0) mapArr[1].get("PixelXDimension");
        vh0 vh0Var2 = (vh0) mapArr[1].get("PixelYDimension");
        if (vh0Var != null && vh0Var2 != null) {
            mapArr[0].put("ImageWidth", vh0Var);
            mapArr[0].put("ImageLength", vh0Var2);
        }
        if (mapArr[4].isEmpty() && m9203n(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        m9203n(mapArr[4]);
        m9208t("ThumbnailOrientation", 0, "Orientation");
        m9208t("ThumbnailImageLength", 0, "ImageLength");
        m9208t("ThumbnailImageWidth", 0, "ImageWidth");
        m9208t("ThumbnailOrientation", 5, "Orientation");
        m9208t("ThumbnailImageLength", 5, "ImageLength");
        m9208t("ThumbnailImageWidth", 5, "ImageWidth");
        m9208t("Orientation", 4, "ThumbnailOrientation");
        m9208t("ImageLength", 4, "ThumbnailImageLength");
        m9208t("ImageWidth", 4, "ThumbnailImageWidth");
    }
}
