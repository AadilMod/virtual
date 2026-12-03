package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class ye3 {

    /* JADX INFO: renamed from: a */
    public static ClassLoader f14922a;

    /* JADX INFO: renamed from: b */
    public static Thread f14923b;

    /* JADX INFO: renamed from: c */
    public static final String[] f14924c = new String[0];

    /* JADX INFO: renamed from: d */
    public static final ii3 f14925d = new ii3("io.grpc.NameResolver.ATTR_BACKEND_SERVICE", 5);

    /* JADX INFO: renamed from: e */
    public static final rj0 f14926e;

    /* JADX INFO: renamed from: f */
    public static final rj0 f14927f;

    /* JADX INFO: renamed from: g */
    public static final rj0[] f14928g;

    /* JADX INFO: renamed from: h */
    public static final String[] f14929h;

    static {
        rj0 rj0Var = new rj0("auth_api_credentials_begin_sign_in", 9L);
        rj0 rj0Var2 = new rj0("auth_api_credentials_sign_out", 2L);
        f14926e = rj0Var2;
        rj0 rj0Var3 = new rj0("auth_api_credentials_authorize", 1L);
        rj0 rj0Var4 = new rj0("auth_api_credentials_revoke_access", 1L);
        rj0 rj0Var5 = new rj0("auth_api_credentials_save_password", 4L);
        rj0 rj0Var6 = new rj0("auth_api_credentials_get_sign_in_intent", 6L);
        f14927f = rj0Var6;
        f14928g = new rj0[]{rj0Var, rj0Var2, rj0Var3, rj0Var4, rj0Var5, rj0Var6, new rj0("auth_api_credentials_save_account_linking_token", 3L), new rj0("auth_api_credentials_get_phone_number_hint_intent", 3L)};
        f14929h = new String[]{"AndroidOpenSSL", "GmsCore_OpenSSL", "Conscrypt"};
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [hf0] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: A */
    public static Boolean m8823A(Context context, String str, String str2) {
        PackageInfo packageInfoM8846o;
        Signature[] apkContentsSigners;
        context.getClass();
        str.getClass();
        str2.getClass();
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (('0' <= cCharAt && cCharAt < ':') || ('a' <= cCharAt && cCharAt < 'g')) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (string.length() == 0 || (packageInfoM8846o = m8846o(context, str)) == null) {
            return null;
        }
        int i2 = Build.VERSION.SDK_INT;
        ?? arrayList = hf0.f4949a;
        if (i2 >= 28) {
            SigningInfo signingInfo = packageInfoM8846o.signingInfo;
            if (signingInfo != null) {
                apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            if (!arrayList.isEmpty()) {
                for (byte[] bArr : arrayList) {
                    if (!string.equals(m8845n("SHA-256", bArr)) || string.equals(m8845n("SHA-1", bArr)) || string.equals(m8845n("MD5", bArr))) {
                        z = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
        apkContentsSigners = packageInfoM8846o.signatures;
        if (apkContentsSigners != null) {
            arrayList = new ArrayList(apkContentsSigners.length);
            for (Signature signature : apkContentsSigners) {
                arrayList.add(signature.toByteArray());
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (!arrayList.isEmpty()) {
            while (r6.hasNext()) {
                if (!string.equals(m8845n("SHA-256", bArr))) {
                }
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: C */
    public static final Object m8824C(td2 td2Var, boolean z, td2 td2Var2, ju0 ju0Var) throws Throwable {
        Object c0924ut;
        Object objM6690D;
        try {
            lt2.m5162g(2, ju0Var);
            c0924ut = ju0Var.invoke(td2Var2, td2Var);
        } catch (ea0 e) {
            Throwable th = e.f3397a;
            td2Var.m6689C(new C0924ut(th, false));
            throw th;
        } catch (Throwable th2) {
            c0924ut = new C0924ut(th2, false);
        }
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        if (c0924ut == enumC0475iy || (objM6690D = td2Var.m6690D(c0924ut)) == dy0.f3234c) {
            return enumC0475iy;
        }
        td2Var.mo735X();
        if (!(objM6690D instanceof C0924ut)) {
            return dy0.m2472y(objM6690D);
        }
        if (!z) {
            Throwable th3 = ((C0924ut) objM6690D).f12982a;
            if ((th3 instanceof zq2) && ((zq2) th3).f15707a == td2Var) {
                if (c0924ut instanceof C0924ut) {
                    throw ((C0924ut) c0924ut).f12982a;
                }
                return c0924ut;
            }
        }
        throw ((C0924ut) objM6690D).f12982a;
    }

    /* JADX INFO: renamed from: D */
    public static final long m8825D(String str, long j, long j2, long j3) {
        String property;
        int i = oo2.f9889a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j;
        }
        Long lM3755A = hl2.m3755A(property);
        if (lM3755A == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lM3755A.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    /* JADX INFO: renamed from: E */
    public static int m8826E(int i, int i2, String str) {
        return (int) m8825D(str, i, 1L, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    /* JADX INFO: renamed from: F */
    public static int m8827F(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00b7 A[Catch: all -> 0x00b3, PHI: r2
      0x00b7: PHI (r2v1 java.lang.Thread) = (r2v0 java.lang.Thread), (r2v11 java.lang.Thread) binds: [B:7:0x000c, B:47:0x00b0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:46:0x00ae, B:61:0x00e5, B:12:0x0023, B:52:0x00b6, B:53:0x00b7, B:64:0x00e9, B:65:0x00ea, B:13:0x0024, B:15:0x0031, B:25:0x004b, B:26:0x0052, B:28:0x005d, B:34:0x0072, B:35:0x0079, B:43:0x008a, B:44:0x00ac, B:18:0x0040, B:54:0x00b8, B:60:0x00e4, B:59:0x00c2), top: B:76:0x0003, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: G */
    public static synchronized ClassLoader m8828G() {
        SecurityException e;
        Thread thread;
        ThreadGroup threadGroup;
        if (f14922a == null) {
            Thread thread2 = f14923b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = f14923b.getContextClassLoader();
                    } catch (SecurityException e2) {
                        String message = e2.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 41);
                        sb.append("Failed to get thread context classloader ");
                        sb.append(message);
                        Log.w("DynamiteLoaderV2CL", sb.toString());
                    }
                }
                f14922a = contextClassLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i = 0;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i2];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i2++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i++;
                                }
                                if (thread == null) {
                                    try {
                                        C0101cc c0101cc = new C0101cc(threadGroup, "GmsDynamite");
                                        try {
                                            c0101cc.setContextClassLoader(null);
                                            c0101cc.start();
                                            thread = c0101cc;
                                        } catch (SecurityException e3) {
                                            e = e3;
                                            thread = c0101cc;
                                            String message2 = e.getMessage();
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(message2).length() + 39);
                                            sb2.append("Failed to enumerate thread/threadgroup ");
                                            sb2.append(message2);
                                            Log.w("DynamiteLoaderV2CL", sb2.toString());
                                        }
                                    } catch (SecurityException e4) {
                                        e = e4;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (SecurityException e5) {
                            e = e5;
                            thread = null;
                        }
                    }
                    thread2 = thread;
                }
                f14923b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = f14923b.getContextClassLoader();
                    }
                }
                f14922a = contextClassLoader;
            }
        }
        return f14922a;
    }

    /* JADX INFO: renamed from: H */
    public static Provider m8829H() {
        for (int i = 0; i < 3; i++) {
            Provider provider = Security.getProvider(f14929h[i]);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public static void m8830J(int i, int i2) {
        String strM8695y;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strM8695y = xx0.m8695y("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    pt1.m6581o(hl0.m3740e(i2, "negative size: "));
                    return;
                }
                strM8695y = xx0.m8695y("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strM8695y);
        }
    }

    /* JADX INFO: renamed from: L */
    public static void m8831L(int i, int i2) {
        if (i < 0 || i > i2) {
            p41.m6406e(m8833N(i, i2, "index"));
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m8832M(int i, int i2, int i3) {
        String strM8833N;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM8833N = m8833N(i, i3, "start index");
            } else {
                strM8833N = (i2 < 0 || i2 > i3) ? m8833N(i2, i3, "end index") : xx0.m8695y("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strM8833N);
        }
    }

    /* JADX INFO: renamed from: N */
    public static String m8833N(int i, int i2, String str) {
        if (i < 0) {
            return xx0.m8695y("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return xx0.m8695y("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        pt1.m6581o(hl0.m3740e(i2, "negative size: "));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final void m8834b(int i) {
        if (i >= 1) {
            return;
        }
        C0933v1.m7864k(hl0.m3740e(i, "Expected positive parallelism level, but got "));
    }

    /* JADX INFO: renamed from: c */
    public static int m8835c(int i, int i2) {
        return AbstractC0997ws.m8325d(i, (Color.alpha(i) * i2) / 255);
    }

    /* JADX INFO: renamed from: d */
    public static float[] m8836d(float[] fArr, int i) {
        if (i < 0) {
            pt1.m6578l();
            return null;
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i, length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX INFO: renamed from: e */
    public static final void m8837e(int i, int i2) {
        if (i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6 A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static jw1[] m8838f(String str) {
        int i;
        String strTrim;
        float[] fArrM8836d;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i4 < str.length()) {
            while (i4 < str.length()) {
                char cCharAt = str.charAt(i4);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i3, i4).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i2) != 'z' || strTrim.charAt(i2) == 'Z') {
                                fArrM8836d = new float[i2];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i5 = i2;
                                    int i6 = 1;
                                    while (i6 < length) {
                                        int i7 = i2;
                                        int i8 = i7;
                                        int i9 = i8;
                                        int i10 = i9;
                                        for (int i11 = i6; i11 < strTrim.length(); i11++) {
                                            char cCharAt2 = strTrim.charAt(i11);
                                            if (cCharAt2 == ' ') {
                                                i7 = 0;
                                                i9 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i7 = 0;
                                                        i9 = 1;
                                                        break;
                                                    case '-':
                                                        if (i11 == i6 || i7 != 0) {
                                                            i7 = 0;
                                                        } else {
                                                            i7 = 0;
                                                            i9 = 1;
                                                            i10 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i8 == 0) {
                                                            i7 = 0;
                                                            i8 = 1;
                                                        } else {
                                                            i7 = 0;
                                                            i9 = 1;
                                                            i10 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i7 = 0;
                                                        break;
                                                }
                                            } else {
                                                i7 = 1;
                                            }
                                            if (i9 != 0) {
                                                if (i6 < i11) {
                                                    fArr[i5] = Float.parseFloat(strTrim.substring(i6, i11));
                                                    i5++;
                                                }
                                                if (i10 != 0) {
                                                    i6 = i11;
                                                } else {
                                                    i6 = i11 + 1;
                                                }
                                                i2 = 0;
                                            }
                                        }
                                        if (i6 < i11) {
                                            fArr[i5] = Float.parseFloat(strTrim.substring(i6, i11));
                                            i5++;
                                        }
                                        if (i10 != 0) {
                                            i6 = i11;
                                        } else {
                                            i6 = i11 + 1;
                                        }
                                        i2 = 0;
                                    }
                                    fArrM8836d = m8836d(fArr, i5);
                                    i2 = 0;
                                } catch (NumberFormatException e) {
                                    C0933v1.m7863j(hl0.m3742g("error in parsing \"", strTrim, "\""), e);
                                    return null;
                                }
                            }
                            arrayList.add(new jw1(strTrim.charAt(i2), fArrM8836d));
                        }
                        i3 = i4;
                        i4++;
                        i2 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i4++;
            }
            strTrim = str.substring(i3, i4).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i2) != 'z') {
                    fArrM8836d = new float[i2];
                } else {
                    fArrM8836d = new float[i2];
                }
                arrayList.add(new jw1(strTrim.charAt(i2), fArrM8836d));
            }
            i3 = i4;
            i4++;
            i2 = 0;
        }
        if (i4 - i3 != 1 || i3 >= str.length()) {
            i = 0;
        } else {
            i = 0;
            arrayList.add(new jw1(str.charAt(i3), new float[0]));
        }
        return (jw1[]) arrayList.toArray(new jw1[i]);
    }

    /* JADX INFO: renamed from: g */
    public static Path m8839g(String str) {
        Path path = new Path();
        try {
            jw1.m4603b(m8838f(str), path);
            return path;
        } catch (RuntimeException e) {
            C0933v1.m7863j("Error in parsing ".concat(str), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final Object m8840h(long j, AbstractC0704ox abstractC0704ox) {
        if (j > 0) {
            C0464im c0464im = new C0464im(1, xx0.m8681j(abstractC0704ox));
            c0464im.m4171t();
            if (j < Long.MAX_VALUE) {
                m8844l(c0464im.f5664e).mo2719g(j, c0464im);
            }
            Object objM4169r = c0464im.m4169r();
            if (objM4169r == EnumC0475iy.f5865a) {
                return objM4169r;
            }
        }
        return fu2.f4218a;
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC0256cy m8841i(Executor executor) {
        AbstractC0256cy abstractC0256cy;
        ia0 ia0Var = executor instanceof ia0 ? (ia0) executor : null;
        return (ia0Var == null || (abstractC0256cy = ia0Var.f5443a) == null) ? new qh0(executor) : abstractC0256cy;
    }

    /* JADX INFO: renamed from: j */
    public static int m8842j(Context context, int i, int i2) {
        Integer numValueOf;
        TypedValue typedValueM6905p = r43.m6905p(context.getTheme(), i);
        if (typedValueM6905p != null) {
            int i3 = typedValueM6905p.resourceId;
            numValueOf = Integer.valueOf(i3 != 0 ? context.getColor(i3) : typedValueM6905p.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i2;
    }

    /* JADX INFO: renamed from: k */
    public static int m8843k(View view, int i) {
        Context context = view.getContext();
        TypedValue typedValueM6907r = r43.m6907r(i, view.getContext(), view.getClass().getCanonicalName());
        int i2 = typedValueM6907r.resourceId;
        return i2 != 0 ? context.getColor(i2) : typedValueM6907r.data;
    }

    /* JADX INFO: renamed from: l */
    public static final i60 m8844l(InterfaceC1113zx interfaceC1113zx) {
        InterfaceC1039xx interfaceC1039xx = interfaceC1113zx.get(vg3.f13363b);
        i60 i60Var = interfaceC1039xx instanceof i60 ? (i60) interfaceC1039xx : null;
        return i60Var == null ? t40.f12233a : i60Var;
    }

    /* JADX INFO: renamed from: n */
    public static String m8845n(String str, byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance(str).digest(bArr);
        bArrDigest.getClass();
        return AbstractC0380gb.m3318b0(bArrDigest, "", new C0488ja(21), 30);
    }

    /* JADX INFO: renamed from: o */
    public static PackageInfo m8846o(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, Build.VERSION.SDK_INT >= 28 ? 134217728 : 64);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public static boolean m8847p(int i) {
        if (i == 0) {
            return false;
        }
        ThreadLocal threadLocal = AbstractC0997ws.f14032a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i);
        int iGreen = Color.green(i);
        int iBlue = Color.blue(i);
        if (dArr.length != 3) {
            pt1.m6581o("outXyz must have a length of 3.");
            return false;
        }
        double d = ((double) iRed) / 255.0d;
        double dPow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        double d2 = ((double) iGreen) / 255.0d;
        double dPow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) iBlue) / 255.0d;
        double dPow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d4 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d4;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d4 / 100.0d > 0.5d;
    }

    /* JADX INFO: renamed from: q */
    public static int m8848q(int i, float f, int i2) {
        return AbstractC0997ws.m8323b(AbstractC0997ws.m8325d(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    /* JADX INFO: renamed from: y */
    public static void m8849y(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    /* JADX INFO: renamed from: B */
    public abstract void mo2619B(ay0 ay0Var);

    /* JADX INFO: renamed from: I */
    public abstract hg3 mo1801I();

    /* JADX INFO: renamed from: K */
    public abstract Integer mo1802K();

    /* JADX INFO: renamed from: a */
    public void m8850a(int i) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0867t9(i, this, 3));
    }

    /* JADX INFO: renamed from: m */
    public abstract String mo2620m();

    /* JADX INFO: renamed from: r */
    public abstract void mo5548r(ak2 ak2Var, fn1 fn1Var);

    /* JADX INFO: renamed from: s */
    public abstract void mo6918s(int i);

    /* JADX INFO: renamed from: t */
    public abstract void mo6919t(Typeface typeface);

    /* JADX INFO: renamed from: u */
    public abstract void mo5549u(fn1 fn1Var);

    /* JADX INFO: renamed from: v */
    public abstract void mo5550v(Object obj);

    /* JADX INFO: renamed from: x */
    public abstract void mo2621x();

    /* JADX INFO: renamed from: z */
    public abstract void mo2622z();

    /* JADX INFO: renamed from: w */
    public void mo5551w() {
    }
}
