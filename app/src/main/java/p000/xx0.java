package p000;

import android.os.Bundle;
import android.util.Log;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class xx0 {

    /* JADX INFO: renamed from: e */
    public static final po2 f14609e;

    /* JADX INFO: renamed from: m */
    public static final ae0 f14611m;

    /* JADX INFO: renamed from: n */
    public static final w11 f14612n;

    /* JADX INFO: renamed from: o */
    public static final vg3 f14613o;

    /* JADX INFO: renamed from: q */
    public static Method f14615q;

    /* JADX INFO: renamed from: r */
    public static boolean f14616r;

    /* JADX INFO: renamed from: a */
    public static final float[][] f14605a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* JADX INFO: renamed from: b */
    public static final float[][] f14606b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* JADX INFO: renamed from: c */
    public static final float[] f14607c = {95.047f, 100.0f, 108.883f};

    /* JADX INFO: renamed from: d */
    public static final float[][] f14608d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* JADX INFO: renamed from: f */
    public static final me0 f14610f = new me0(1);

    /* JADX INFO: renamed from: p */
    public static final Object f14614p = new Object();

    /* JADX INFO: renamed from: s */
    public static final rj0 f14617s = new rj0("account_capability_api", 1);

    /* JADX INFO: renamed from: t */
    public static final rj0 f14618t = new rj0("google_auth_service_accounts", 2);

    /* JADX INFO: renamed from: u */
    public static final rj0 f14619u = new rj0("google_auth_service_token", 3);

    static {
        int i = 23;
        f14609e = new po2(i);
        f14611m = new ae0(i);
        f14612n = new w11(i);
        f14613o = new vg3(i);
    }

    /* JADX INFO: renamed from: A */
    public static byte[] m8671A(byte[] bArr) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("Private key must have 32 bytes.");
        }
        byte[] bArr2 = new byte[32];
        bArr2[0] = 9;
        return m8694x(bArr, bArr2);
    }

    /* JADX INFO: renamed from: B */
    public static String m8672B(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String str = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(str), (Throwable) e);
            return "<" + str + " threw " + e.getClass().getName() + '>';
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Exception m8673a(C0405h c0405h, String str, Exception exc) {
        if (!(exc instanceof C0930uz)) {
            if (exc instanceof bx0) {
                return new bx0(c0405h, str);
            }
            throw new pt0();
        }
        String strConcat = "androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/".concat(c0405h.f4757a);
        C0930uz c0930uz = new C0930uz(str, strConcat);
        if (strConcat.length() > 0) {
            return c0930uz;
        }
        pt1.m6581o("type must not be empty");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static e60 m8674b(InterfaceC0440hy interfaceC0440hy, ju0 ju0Var) {
        e60 e60Var = new e60(by0.m1254s(interfaceC0440hy, ef0.f3479a), true);
        e60Var.m7402W(EnumC0549ky.f6995a, e60Var, ju0Var);
        return e60Var;
    }

    /* JADX INFO: renamed from: c */
    public static void m8675c(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0933v1.m7865l(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static InterfaceC0659nx m8676d(InterfaceC0659nx interfaceC0659nx, InterfaceC0659nx interfaceC0659nx2, ju0 ju0Var) {
        ju0Var.getClass();
        if (ju0Var instanceof AbstractC0422hg) {
            return ((AbstractC0422hg) ju0Var).create(interfaceC0659nx, interfaceC0659nx2);
        }
        InterfaceC1113zx context = interfaceC0659nx2.getContext();
        return context == ef0.f3479a ? new z71(interfaceC0659nx2, interfaceC0659nx, ju0Var) : new a81(interfaceC0659nx2, context, ju0Var, interfaceC0659nx);
    }

    /* JADX INFO: renamed from: e */
    public static void m8677e(int i, String str, String str2, Object... objArr) {
        if (li2.m5079t(i) >= 1) {
            String strM3742g = hl0.m3742g("(27.1.0) [", str, "]: ");
            if (objArr.length > 0) {
                for (int i2 = 0; i2 < objArr.length; i2++) {
                    Object obj = objArr[i2];
                    if (obj != null) {
                        if (obj instanceof AbstractC0783r0) {
                            int iMo4884c = ((kw0) ((AbstractC0783r0) obj)).mo4884c(null);
                            if (iMo4884c > 131072) {
                                objArr[i2] = li2.m5069j("<", obj.getClass().getSimpleName(), " truncated for logging (Size: ", iMo4884c >= 1048576 ? String.format("%.2f MB", Double.valueOf(((double) iMo4884c) / 1048576.0d)) : String.format("%.1f KB", Double.valueOf(((double) iMo4884c) / 1024.0d)), ")>");
                            }
                        } else if (obj instanceof String) {
                            String str3 = (String) obj;
                            if (str3.length() > 4096) {
                                objArr[i2] = str3.substring(0, 4096).concat("... <String truncated>");
                            }
                        }
                    }
                }
            }
            if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            String strConcat = strM3742g.concat(str2);
            int iM5079t = li2.m5079t(i);
            if (iM5079t == 1) {
                Log.w("Firestore", strConcat);
            } else {
                if (iM5079t != 2) {
                    return;
                }
                C0933v1.m7860g("Trying to log something on level NONE");
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final Bundle m8678g(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        pt1.m6581o(hl0.m3742g("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static void m8679h(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        C0933v1.m7857d("hardAssert failed: ".concat(String.format(str, objArr)));
    }

    /* JADX INFO: renamed from: i */
    public static int m8680i(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        boolean z = f4 > 0.008856452f;
        float f5 = z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f14607c;
        return AbstractC0997ws.m8322a(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC0659nx m8681j(InterfaceC0659nx interfaceC0659nx) {
        InterfaceC0659nx interfaceC0659nxIntercepted;
        interfaceC0659nx.getClass();
        AbstractC0704ox abstractC0704ox = interfaceC0659nx instanceof AbstractC0704ox ? (AbstractC0704ox) interfaceC0659nx : null;
        return (abstractC0704ox == null || (interfaceC0659nxIntercepted = abstractC0704ox.intercepted()) == null) ? interfaceC0659nx : interfaceC0659nxIntercepted;
    }

    /* JADX INFO: renamed from: k */
    public static jj2 m8682k(InterfaceC0440hy interfaceC0440hy, ju0 ju0Var) {
        jj2 jj2Var = new jj2(by0.m1254s(interfaceC0440hy, ef0.f3479a), true);
        jj2Var.m7402W(EnumC0549ky.f6995a, jj2Var, ju0Var);
        return jj2Var;
    }

    /* JADX INFO: renamed from: l */
    public static float m8683l(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    /* JADX INFO: renamed from: n */
    public static String m8684n(List list) {
        if (list.isEmpty()) {
            return "/";
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!z) {
                sb.append("/");
            }
            sb.append(str);
            z = false;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: o */
    public static kn1 m8685o(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i = byteBufferDuplicate.getShort() & 65535;
        if (i > 100) {
            qm0.m6795e("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                j = -1;
                break;
            }
            int i3 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i3) {
                break;
            }
            i2++;
        }
        if (j != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i4 = 0; i4 < j2; i4++) {
                int i5 = byteBufferDuplicate.getInt();
                long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i5 || 1701669481 == i5) {
                    byteBufferDuplicate.position((int) (j3 + j));
                    kn1 kn1Var = new kn1(2);
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    kn1Var.f949d = byteBufferDuplicate;
                    kn1Var.f946a = iPosition;
                    int i6 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    kn1Var.f947b = i6;
                    kn1Var.f948c = ((ByteBuffer) kn1Var.f949d).getShort(i6);
                    return kn1Var;
                }
            }
        }
        qm0.m6795e("Cannot read metadata.");
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static final String m8686p(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i = reader.read(cArr);
        while (i >= 0) {
            stringWriter.write(cArr, 0, i);
            i = reader.read(cArr);
        }
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: q */
    public static Object m8687q(ju0 ju0Var) throws Throwable {
        long jMo2703B;
        Thread threadCurrentThread = Thread.currentThread();
        vg3 vg3Var = vg3.f13363b;
        zg0 zg0VarM5135a = lq2.m5135a();
        InterfaceC1113zx interfaceC1113zxM1246k = by0.m1246k(ef0.f3479a, zg0VarM5135a, true);
        q50 q50Var = ja0.f6084a;
        if (interfaceC1113zxM1246k != q50Var && interfaceC1113zxM1246k.get(vg3Var) == null) {
            interfaceC1113zxM1246k = interfaceC1113zxM1246k.plus(q50Var);
        }
        C0726pi c0726pi = new C0726pi(interfaceC1113zxM1246k, threadCurrentThread, zg0VarM5135a);
        c0726pi.m7402W(EnumC0549ky.f6995a, c0726pi, ju0Var);
        zg0 zg0Var = c0726pi.f10340m;
        if (zg0Var != null) {
            int i = zg0.f15485f;
            zg0Var.m9185A(false);
        }
        while (true) {
            if (zg0Var != null) {
                try {
                    jMo2703B = zg0Var.mo2703B();
                } catch (Throwable th) {
                    if (zg0Var != null) {
                        int i2 = zg0.f15485f;
                        zg0Var.m9187z(false);
                    }
                    throw th;
                }
            } else {
                jMo2703B = Long.MAX_VALUE;
            }
            if (!(c0726pi.m6716w() instanceof y41)) {
                break;
            }
            LockSupport.parkNanos(c0726pi, jMo2703B);
            if (Thread.interrupted()) {
                c0726pi.m6704i(new InterruptedException());
            }
        }
        if (zg0Var != null) {
            int i3 = zg0.f15485f;
            zg0Var.m9187z(false);
        }
        Object objM2472y = dy0.m2472y(c0726pi.m6716w());
        C0924ut c0924ut = objM2472y instanceof C0924ut ? (C0924ut) objM2472y : null;
        if (c0924ut == null) {
            return objM2472y;
        }
        throw c0924ut.f12982a;
    }

    /* JADX INFO: renamed from: r */
    public static ArrayList m8688r(String str) {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.split("/", -1);
        for (int i = 0; i < strArrSplit.length; i++) {
            if (!strArrSplit[i].isEmpty()) {
                arrayList.add(strArrSplit[i]);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m8689s(r12 r12Var, xq0 xq0Var, ku0 ku0Var) {
        if (!(r12Var instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) r12Var).call();
            if (objCall == null) {
                nf0.m5619a(xq0Var);
                return true;
            }
            try {
                Object objApply = ku0Var.apply(objCall);
                xk1.m8604v(objApply, "The mapper returned a null Publisher");
                r12 r12Var2 = (r12) objApply;
                if (!(r12Var2 instanceof Callable)) {
                    r12Var2.mo3117a(xq0Var);
                    return true;
                }
                try {
                    Object objCall2 = ((Callable) r12Var2).call();
                    if (objCall2 == null) {
                        nf0.m5619a(xq0Var);
                        return true;
                    }
                    xq0Var.mo1796g(new wc2(xq0Var, objCall2));
                    return true;
                } catch (Throwable th) {
                    lt2.m5156N(th);
                    nf0.m5620c(th, xq0Var);
                    return true;
                }
            } catch (Throwable th2) {
                lt2.m5156N(th2);
                nf0.m5620c(th2, xq0Var);
                return true;
            }
        } catch (Throwable th3) {
            lt2.m5156N(th3);
            nf0.m5620c(th3, xq0Var);
            return true;
        }
    }

    /* JADX INFO: renamed from: t */
    public static final Object m8690t(InterfaceC1113zx interfaceC1113zx, ju0 ju0Var, InterfaceC0659nx interfaceC0659nx) throws Throwable {
        InterfaceC1113zx context = interfaceC0659nx.getContext();
        InterfaceC1113zx interfaceC1113zxPlus = !((Boolean) interfaceC1113zx.fold(Boolean.FALSE, new C0453ia(4))).booleanValue() ? context.plus(interfaceC1113zx) : by0.m1246k(context, interfaceC1113zx, false);
        ay0.m754l(interfaceC1113zxPlus);
        if (interfaceC1113zxPlus == context) {
            td2 td2Var = new td2(interfaceC0659nx, interfaceC1113zxPlus);
            return ye3.m8824C(td2Var, true, td2Var, ju0Var);
        }
        vg3 vg3Var = vg3.f13363b;
        if (mb1.m5298b(interfaceC1113zxPlus.get(vg3Var), context.get(vg3Var))) {
            au2 au2Var = new au2(interfaceC0659nx, interfaceC1113zxPlus);
            InterfaceC1113zx interfaceC1113zx2 = au2Var.f12167e;
            Object objM7899x = v41.m7899x(interfaceC1113zx2, null);
            try {
                return ye3.m8824C(au2Var, true, au2Var, ju0Var);
            } finally {
                v41.m7896s(interfaceC1113zx2, objM7899x);
            }
        }
        ga0 ga0Var = new ga0(interfaceC0659nx, interfaceC1113zxPlus);
        try {
            gf2.m3366x(m8681j(m8676d(ga0Var, ga0Var, ju0Var)), fu2.f4218a);
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ga0.f4412m;
            do {
                int i = atomicIntegerFieldUpdater.get(ga0Var);
                if (i != 0) {
                    if (i != 2) {
                        C0933v1.m7860g("Already suspended");
                        return null;
                    }
                    Object objM2472y = dy0.m2472y(ga0Var.m6716w());
                    if (objM2472y instanceof C0924ut) {
                        throw ((C0924ut) objM2472y).f12982a;
                    }
                    return objM2472y;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(ga0Var, 0, 1));
            return EnumC0475iy.f5865a;
        } catch (Throwable th) {
            th = th;
            if (th instanceof ea0) {
                th = ((ea0) th).f3397a;
            }
            ga0Var.resumeWith(iw2.m4260j(th));
            throw th;
        }
    }

    /* JADX INFO: renamed from: u */
    public static Object m8691u(ju0 ju0Var, Object obj, InterfaceC0659nx interfaceC0659nx) {
        ju0Var.getClass();
        InterfaceC1113zx context = interfaceC0659nx.getContext();
        Object b81Var = context == ef0.f3479a ? new b81(interfaceC0659nx) : new c81(interfaceC0659nx, context);
        lt2.m5162g(2, ju0Var);
        return ju0Var.invoke(obj, b81Var);
    }

    /* JADX INFO: renamed from: v */
    public static float m8692v() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    /* JADX INFO: renamed from: w */
    public static hg3 m8693w(byte[] bArr, af3 af3Var) {
        rg3 rg3Var = (rg3) af3Var.zzb(rg3.class);
        if (rg3Var == null) {
            xv2.m8669l("Provided configuration cannot be used to parse ProtoParametersFormat.");
            return null;
        }
        try {
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            x83 x83VarM8489x = x83.m8489x(bArr, md3.f7734a);
            return rg3Var.mo1793i(za3.m9098b(x83VarM8489x.m8492z(), x83VarM8489x.m8491y(), f40.m2924c0(x83VarM8489x.m8490C())));
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }

    /* JADX INFO: renamed from: x */
    public static byte[] m8694x(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        int i;
        if (bArr.length != 32) {
            throw new InvalidKeyException("Private key must have 32 bytes.");
        }
        long[] jArr = new long[11];
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 32);
        int i2 = 0;
        bArrCopyOf[0] = (byte) (bArrCopyOf[0] & 248);
        int i3 = bArrCopyOf[31] & 127;
        bArrCopyOf[31] = (byte) i3;
        bArrCopyOf[31] = (byte) (i3 | 64);
        if (bArr2.length != 32) {
            throw new InvalidKeyException("Public key length is not 32-byte");
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr2, 32);
        bArrCopyOf2[31] = (byte) (bArrCopyOf2[31] & 127);
        for (int i4 = 0; i4 < 7; i4++) {
            byte[][] bArr3 = ho3.f5107f;
            if (MessageDigest.isEqual(bArr3[i4], bArrCopyOf2)) {
                throw new InvalidKeyException("Banned public key: ".concat(f40.m2913T(bArr3[i4])));
            }
        }
        int i5 = 10;
        long[] jArr2 = new long[10];
        int i6 = 0;
        while (true) {
            i = 8;
            if (i6 >= i5) {
                break;
            }
            int i7 = iw2.f5856j[i6];
            int i8 = bArrCopyOf2[i7] & 255;
            jArr2[i6] = (((((((long) (bArrCopyOf2[i7 + 1] & 255)) << 8) | ((long) i8)) | (((long) (bArrCopyOf2[i7 + 2] & 255)) << 16)) | (((long) (bArrCopyOf2[i7 + 3] & 255)) << 24)) >> iw2.f5857k[i6]) & ((long) iw2.f5858l[i6 & 1]);
            i6++;
            i2 = i2;
            i5 = 10;
        }
        int i9 = i2;
        int i10 = 19;
        long[] jArr3 = new long[19];
        long[] jArr4 = new long[19];
        jArr4[i9] = 1;
        long[] jArr5 = new long[19];
        jArr5[i9] = 1;
        long[] jArr6 = new long[19];
        long[] jArr7 = new long[19];
        long[] jArr8 = new long[19];
        jArr8[i9] = 1;
        long[] jArr9 = new long[19];
        long[] jArr10 = new long[19];
        jArr10[i9] = 1;
        System.arraycopy(jArr2, i9, jArr3, i9, 10);
        int i11 = 0;
        while (i11 < 32) {
            int i12 = bArrCopyOf[31 - i11] & 255;
            long[] jArr11 = jArr10;
            long[] jArr12 = jArr9;
            long[] jArr13 = jArr8;
            long[] jArr14 = jArr7;
            long[] jArr15 = jArr6;
            long[] jArr16 = jArr5;
            int i13 = 0;
            while (i13 < i) {
                int i14 = (i12 >> (7 - i13)) & 1;
                ho3.m3817u(jArr16, jArr3, i14);
                ho3.m3817u(jArr15, jArr4, i14);
                byte[] bArr4 = bArrCopyOf;
                long[] jArrCopyOf = Arrays.copyOf(jArr16, 10);
                long[] jArr17 = new long[i10];
                int i15 = i12;
                long[] jArr18 = new long[i10];
                int i16 = i11;
                long[] jArr19 = new long[i10];
                int i17 = i13;
                long[] jArr20 = new long[i10];
                long[] jArr21 = jArr;
                long[] jArr22 = new long[i10];
                long[] jArr23 = new long[i10];
                long[] jArr24 = new long[i10];
                iw2.m4250V(jArr16, jArr16, jArr15);
                iw2.m4249U(jArr15, jArrCopyOf, jArr15);
                long[] jArrCopyOf2 = Arrays.copyOf(jArr3, 10);
                iw2.m4250V(jArr3, jArr3, jArr4);
                iw2.m4249U(jArr4, jArrCopyOf2, jArr4);
                iw2.m4244P(jArr20, jArr3, jArr15);
                iw2.m4244P(jArr22, jArr16, jArr4);
                iw2.m4247S(jArr20);
                iw2.m4246R(jArr20);
                iw2.m4247S(jArr22);
                iw2.m4246R(jArr22);
                long[] jArr25 = jArr3;
                System.arraycopy(jArr20, 0, jArrCopyOf2, 0, 10);
                iw2.m4250V(jArr20, jArr20, jArr22);
                iw2.m4249U(jArr22, jArrCopyOf2, jArr22);
                iw2.m4248T(jArr24, jArr20);
                iw2.m4248T(jArr23, jArr22);
                iw2.m4244P(jArr22, jArr23, jArr2);
                iw2.m4247S(jArr22);
                iw2.m4246R(jArr22);
                System.arraycopy(jArr24, 0, jArr14, 0, 10);
                System.arraycopy(jArr22, 0, jArr13, 0, 10);
                iw2.m4248T(jArr18, jArr16);
                iw2.m4248T(jArr19, jArr15);
                iw2.m4244P(jArr12, jArr18, jArr19);
                iw2.m4247S(jArr12);
                iw2.m4246R(jArr12);
                iw2.m4249U(jArr19, jArr18, jArr19);
                Arrays.fill(jArr17, 10, 18, 0L);
                int i18 = 0;
                for (int i19 = 10; i18 < i19; i19 = 10) {
                    jArr17[i18] = jArr19[i18] * 121665;
                    i18++;
                }
                iw2.m4246R(jArr17);
                iw2.m4250V(jArr17, jArr17, jArr18);
                long[] jArr26 = jArr11;
                iw2.m4244P(jArr26, jArr19, jArr17);
                iw2.m4247S(jArr26);
                iw2.m4246R(jArr26);
                ho3.m3817u(jArr12, jArr14, i14);
                ho3.m3817u(jArr26, jArr13, i14);
                i13 = i17 + 1;
                long[] jArr27 = jArr13;
                jArr13 = jArr4;
                jArr4 = jArr27;
                long[] jArr28 = jArr12;
                jArr12 = jArr16;
                jArr16 = jArr28;
                jArr11 = jArr15;
                jArr3 = jArr14;
                i12 = i15;
                i11 = i16;
                jArr = jArr21;
                jArr14 = jArr25;
                i10 = 19;
                i = 8;
                jArr15 = jArr26;
                bArrCopyOf = bArr4;
            }
            i11++;
            jArr5 = jArr16;
            jArr6 = jArr15;
            jArr7 = jArr14;
            jArr8 = jArr13;
            jArr9 = jArr12;
            i10 = 19;
            i = 8;
            jArr10 = jArr11;
            bArrCopyOf = bArrCopyOf;
        }
        long[] jArr29 = jArr;
        long[] jArr30 = new long[10];
        long[] jArr31 = new long[10];
        long[] jArr32 = new long[10];
        long[] jArr33 = new long[10];
        long[] jArr34 = new long[10];
        long[] jArr35 = new long[10];
        long[] jArr36 = new long[10];
        long[] jArr37 = new long[10];
        long[] jArr38 = new long[10];
        long[] jArr39 = new long[10];
        long[] jArr40 = jArr3;
        long[] jArr41 = new long[10];
        iw2.m4248T(jArr31, jArr6);
        iw2.m4248T(jArr41, jArr31);
        iw2.m4248T(jArr39, jArr41);
        iw2.m4241M(jArr32, jArr39, jArr6);
        iw2.m4241M(jArr33, jArr32, jArr31);
        iw2.m4248T(jArr39, jArr33);
        iw2.m4241M(jArr34, jArr39, jArr32);
        iw2.m4248T(jArr39, jArr34);
        iw2.m4248T(jArr41, jArr39);
        iw2.m4248T(jArr39, jArr41);
        iw2.m4248T(jArr41, jArr39);
        iw2.m4248T(jArr39, jArr41);
        iw2.m4241M(jArr35, jArr39, jArr34);
        iw2.m4248T(jArr39, jArr35);
        iw2.m4248T(jArr41, jArr39);
        for (int i20 = 2; i20 < 10; i20 += 2) {
            iw2.m4248T(jArr39, jArr41);
            iw2.m4248T(jArr41, jArr39);
        }
        iw2.m4241M(jArr36, jArr41, jArr35);
        iw2.m4248T(jArr39, jArr36);
        iw2.m4248T(jArr41, jArr39);
        for (int i21 = 2; i21 < 20; i21 += 2) {
            iw2.m4248T(jArr39, jArr41);
            iw2.m4248T(jArr41, jArr39);
        }
        iw2.m4241M(jArr39, jArr41, jArr36);
        iw2.m4248T(jArr41, jArr39);
        iw2.m4248T(jArr39, jArr41);
        for (int i22 = 2; i22 < 10; i22 += 2) {
            iw2.m4248T(jArr41, jArr39);
            iw2.m4248T(jArr39, jArr41);
        }
        iw2.m4241M(jArr37, jArr39, jArr35);
        iw2.m4248T(jArr39, jArr37);
        iw2.m4248T(jArr41, jArr39);
        for (int i23 = 2; i23 < 50; i23 += 2) {
            iw2.m4248T(jArr39, jArr41);
            iw2.m4248T(jArr41, jArr39);
        }
        iw2.m4241M(jArr38, jArr41, jArr37);
        iw2.m4248T(jArr41, jArr38);
        iw2.m4248T(jArr39, jArr41);
        for (int i24 = 2; i24 < 100; i24 += 2) {
            iw2.m4248T(jArr41, jArr39);
            iw2.m4248T(jArr39, jArr41);
        }
        iw2.m4241M(jArr41, jArr39, jArr38);
        iw2.m4248T(jArr39, jArr41);
        iw2.m4248T(jArr41, jArr39);
        for (int i25 = 2; i25 < 50; i25 += 2) {
            iw2.m4248T(jArr39, jArr41);
            iw2.m4248T(jArr41, jArr39);
        }
        iw2.m4241M(jArr39, jArr41, jArr37);
        iw2.m4248T(jArr41, jArr39);
        iw2.m4248T(jArr39, jArr41);
        iw2.m4248T(jArr41, jArr39);
        iw2.m4248T(jArr39, jArr41);
        iw2.m4248T(jArr41, jArr39);
        iw2.m4241M(jArr30, jArr41, jArr33);
        iw2.m4241M(jArr29, jArr5, jArr30);
        long[] jArr42 = new long[10];
        long[] jArr43 = new long[10];
        long[] jArr44 = new long[11];
        long[] jArr45 = new long[11];
        long[] jArr46 = new long[11];
        iw2.m4241M(jArr42, jArr2, jArr29);
        iw2.m4250V(jArr43, jArr2, jArr29);
        long[] jArr47 = new long[10];
        jArr47[0] = 486662;
        iw2.m4250V(jArr45, jArr43, jArr47);
        iw2.m4241M(jArr45, jArr45, jArr4);
        iw2.m4250V(jArr45, jArr45, jArr40);
        iw2.m4241M(jArr45, jArr45, jArr42);
        iw2.m4241M(jArr45, jArr45, jArr40);
        for (int i26 = 0; i26 < 10; i26++) {
            jArr44[i26] = jArr45[i26] * 4;
        }
        iw2.m4246R(jArr44);
        iw2.m4241M(jArr45, jArr42, jArr4);
        iw2.m4249U(jArr45, jArr45, jArr4);
        iw2.m4241M(jArr46, jArr43, jArr40);
        iw2.m4250V(jArr45, jArr45, jArr46);
        iw2.m4248T(jArr45, jArr45);
        if (MessageDigest.isEqual(iw2.m4251W(jArr44), iw2.m4251W(jArr45))) {
            return iw2.m4251W(jArr29);
        }
        C0933v1.m7860g("Arithmetic error in curve multiplication with the public key: ".concat(f40.m2913T(bArr2)));
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static String m8695y(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i >= length || (iIndexOf = str.indexOf("%s", i2)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i2, iIndexOf);
            sb.append(m8672B(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(m8672B(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: z */
    public static byte[] m8696z(hg3 hg3Var, af3 af3Var) {
        rg3 rg3Var = (rg3) af3Var.zzb(rg3.class);
        if (rg3Var == null) {
            xv2.m8669l("Provided configuration cannot be used to serialize in ProtoParametersFormat.");
            return null;
        }
        za3 za3VarMo1792h = rg3Var.mo1792h(hg3Var);
        w83 w83VarM8486u = x83.m8486u();
        w83VarM8486u.m8194d((String) za3VarMo1792h.f15363c);
        w83VarM8486u.m8195e((hd3) za3VarMo1792h.f15362b);
        w83VarM8486u.m8196f(f40.m2932h0((pg3) za3VarMo1792h.f15364d));
        return ((x83) w83VarM8486u.m5853b()).m1023e();
    }

    /* JADX INFO: renamed from: f */
    public abstract xx0 mo5200f(C1067yo c1067yo);

    /* JADX INFO: renamed from: m */
    public abstract rr1 mo5201m();
}
