package p000;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class b50 implements q31 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f1145a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b */
    public static final byte[] f1146b = "MPF".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: c */
    public static final int[] f1147c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: renamed from: g */
    public static int m920g(a50 a50Var, cw1 cw1Var) {
        try {
            int iMo90m = a50Var.mo90m();
            if ((iMo90m & 65496) != 65496 && iMo90m != 19789 && iMo90m != 18761) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iM925l = m925l(a50Var, 225);
            if (iM925l == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            byte[] bArr = (byte[]) cw1Var.m2040g(iM925l, byte[].class);
            try {
                return m926m(a50Var, bArr, iM925l);
            } finally {
                cw1Var.m2053y(bArr);
            }
        } catch (z40 unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: h */
    public static ImageHeaderParser$ImageType m921h(a50 a50Var) {
        try {
            int iMo90m = a50Var.mo90m();
            if (iMo90m == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int iMo89d = (iMo90m << 8) | a50Var.mo89d();
            if (iMo89d == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int iMo89d2 = (iMo89d << 8) | a50Var.mo89d();
            if (iMo89d2 == -1991225785) {
                a50Var.skip(21L);
                try {
                    return a50Var.mo89d() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (z40 unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (iMo89d2 != 1380533830) {
                return m927n(a50Var, iMo89d2);
            }
            a50Var.skip(4L);
            if (((a50Var.mo90m() << 16) | a50Var.mo90m()) != 1464156752) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int iMo90m2 = (a50Var.mo90m() << 16) | a50Var.mo90m();
            if ((iMo90m2 & (-256)) != 1448097792) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int i = iMo90m2 & 255;
            if (i != 88) {
                if (i != 76) {
                    return ImageHeaderParser$ImageType.WEBP;
                }
                a50Var.skip(4L);
                return (a50Var.mo89d() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            a50Var.skip(4L);
            short sMo89d = a50Var.mo89d();
            if ((sMo89d & 2) != 0) {
                return ImageHeaderParser$ImageType.ANIMATED_WEBP;
            }
            return (sMo89d & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
        } catch (z40 unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m922i(a50 a50Var, cw1 cw1Var) {
        boolean zM923j;
        if (m921h(a50Var) != ImageHeaderParser$ImageType.JPEG) {
            return false;
        }
        int iM925l = m925l(a50Var, 226);
        while (iM925l > 0) {
            byte[] bArr = (byte[]) cw1Var.m2040g(iM925l, byte[].class);
            try {
                if (a50Var.mo88b(bArr, iM925l) != iM925l) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                    zM923j = false;
                } else {
                    zM923j = m923j(iM925l, bArr, f1146b);
                }
                if (zM923j) {
                    cw1Var.m2053y(bArr);
                    return true;
                }
                cw1Var.m2053y(bArr);
                iM925l = m925l(a50Var, 226);
            } catch (Throwable th) {
                cw1Var.m2053y(bArr);
                throw th;
            }
        }
        Log.isLoggable("DfltImageHeaderParser", 2);
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m923j(int i, byte[] bArr, byte[] bArr2) {
        boolean z = (bArr == null || bArr2 == null || i <= bArr2.length) ? false : true;
        if (z) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m924k(int i) {
        return i == 1751476579 || i == 1751476600 || i == 1751479907 || i == 1751479928 || i == 1835623985 || i == 1836279345;
    }

    /* JADX INFO: renamed from: l */
    public static int m925l(a50 a50Var, int i) {
        while (a50Var.mo89d() == 255) {
            short sMo89d = a50Var.mo89d();
            if (sMo89d == 218) {
                return -1;
            }
            if (sMo89d == 217) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iMo90m = a50Var.mo90m() - 2;
            if (sMo89d == i) {
                return iMo90m;
            }
            long j = iMo90m;
            if (a50Var.skip(j) != j) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public static int m926m(a50 a50Var, byte[] bArr, int i) {
        ByteOrder byteOrder;
        if (a50Var.mo88b(bArr, i) != i) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        if (!m923j(i, bArr, f1145a)) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        short s = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
        if (s == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (s != 19789) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        byteBuffer.order(byteOrder);
        int i2 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
        int i3 = i2 + 6;
        short s2 = byteBuffer.remaining() - i3 >= 2 ? byteBuffer.getShort(i3) : (short) -1;
        for (int i4 = 0; i4 < s2; i4++) {
            int i5 = (i4 * 12) + i2 + 8;
            if ((byteBuffer.remaining() - i5 >= 2 ? byteBuffer.getShort(i5) : (short) -1) == 274) {
                int i6 = i5 + 2;
                short s3 = byteBuffer.remaining() - i6 >= 2 ? byteBuffer.getShort(i6) : (short) -1;
                if (s3 < 1 || s3 > 12) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    int i7 = i5 + 4;
                    int i8 = byteBuffer.remaining() - i7 >= 4 ? byteBuffer.getInt(i7) : -1;
                    if (i8 < 0) {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                    } else {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                        int i9 = i8 + f1147c[s3];
                        if (i9 > 4) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        } else {
                            int i10 = i5 + 8;
                            if (i10 < 0 || i10 > byteBuffer.remaining()) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            } else {
                                if (i9 >= 0 && i9 + i10 <= byteBuffer.remaining()) {
                                    if (byteBuffer.remaining() - i10 >= 2) {
                                        return byteBuffer.getShort(i10);
                                    }
                                    return -1;
                                }
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public static ImageHeaderParser$ImageType m927n(a50 a50Var, int i) {
        if (((a50Var.mo90m() << 16) | a50Var.mo90m()) != 1718909296) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int iMo90m = (a50Var.mo90m() << 16) | a50Var.mo90m();
        if (iMo90m == 1635150195) {
            return ImageHeaderParser$ImageType.ANIMATED_AVIF;
        }
        int i2 = 0;
        boolean z = iMo90m == 1635150182;
        boolean zM924k = m924k(iMo90m);
        a50Var.skip(4L);
        int i3 = i - 16;
        if (i3 % 4 == 0) {
            while (i2 < 5 && i3 > 0) {
                int iMo90m2 = (a50Var.mo90m() << 16) | a50Var.mo90m();
                if (iMo90m2 == 1635150195) {
                    return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                if (iMo90m2 == 1635150182) {
                    z = true;
                } else if (m924k(iMo90m2)) {
                    zM924k = true;
                }
                i2++;
                i3 -= 4;
            }
        }
        if (z) {
            return ImageHeaderParser$ImageType.AVIF;
        }
        return zM924k ? ImageHeaderParser$ImageType.HEIF : ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // p000.q31
    /* JADX INFO: renamed from: a */
    public final ImageHeaderParser$ImageType mo223a(ByteBuffer byteBuffer) {
        f40.m2929f(byteBuffer, "Argument must not be null");
        return m921h(new y40(byteBuffer));
    }

    @Override // p000.q31
    /* JADX INFO: renamed from: b */
    public final boolean mo224b(InputStream inputStream, cw1 cw1Var) {
        f40.m2929f(inputStream, "Argument must not be null");
        my0 my0Var = new my0(inputStream, 13);
        f40.m2929f(cw1Var, "Argument must not be null");
        return m922i(my0Var, cw1Var);
    }

    @Override // p000.q31
    /* JADX INFO: renamed from: c */
    public final ImageHeaderParser$ImageType mo225c(InputStream inputStream) {
        return m921h(new my0(inputStream, 13));
    }

    @Override // p000.q31
    /* JADX INFO: renamed from: d */
    public final boolean mo226d(ByteBuffer byteBuffer, cw1 cw1Var) {
        y40 y40Var = new y40(byteBuffer);
        f40.m2929f(cw1Var, "Argument must not be null");
        return m922i(y40Var, cw1Var);
    }

    @Override // p000.q31
    /* JADX INFO: renamed from: e */
    public final int mo227e(InputStream inputStream, cw1 cw1Var) {
        my0 my0Var = new my0(inputStream, 13);
        f40.m2929f(cw1Var, "Argument must not be null");
        return m920g(my0Var, cw1Var);
    }

    @Override // p000.q31
    /* JADX INFO: renamed from: f */
    public final int mo228f(ByteBuffer byteBuffer, cw1 cw1Var) {
        y40 y40Var = new y40(byteBuffer);
        f40.m2929f(cw1Var, "Argument must not be null");
        return m920g(y40Var, cw1Var);
    }
}
