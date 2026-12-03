package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public abstract class lt2 {

    /* JADX INFO: renamed from: b */
    public static final s31 f7450b;

    /* JADX INFO: renamed from: c */
    public static s31 f7451c;

    /* JADX INFO: renamed from: a */
    public static final kc0 f7449a = new kc0(9);

    /* JADX INFO: renamed from: d */
    public static final byte[] f7452d = new byte[0];

    /* JADX INFO: renamed from: e */
    public static final so3 f7453e = new so3(dm3.class, new tk3(7));

    /* JADX INFO: renamed from: f */
    public static final qo3 f7454f = new qo3("type.googleapis.com/google.crypto.tink.HpkePrivateKey", new uk3(7));

    /* JADX INFO: renamed from: m */
    public static final ao3 f7455m = new ao3(fm3.class, new rk3(8));

    /* JADX INFO: renamed from: n */
    public static final yn3 f7456n = new yn3("type.googleapis.com/google.crypto.tink.HpkePublicKey", new sk3(8));

    /* JADX INFO: renamed from: o */
    public static final ao3 f7457o = new ao3(em3.class, new tk3(8));

    /* JADX INFO: renamed from: p */
    public static final yn3 f7458p = new yn3("type.googleapis.com/google.crypto.tink.HpkePrivateKey", new uk3(8));

    static {
        Object obj = null;
        f7450b = new s31(obj, obj, obj, 12);
    }

    /* JADX INFO: renamed from: A */
    public static final boolean m5145A(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    /* JADX INFO: renamed from: B */
    public static String m5146B(String str, Object... objArr) {
        int iIndexOf;
        String strValueOf = String.valueOf(str);
        StringBuilder sb = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i = 0;
        int i2 = 0;
        while (i < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i2)) != -1) {
            sb.append((CharSequence) strValueOf, i2, iIndexOf);
            sb.append(m5147C(objArr[i]));
            i2 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) strValueOf, i2, strValueOf.length());
        if (i < objArr.length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(m5147C(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: C */
    public static String m5147C(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String str = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
            Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str), (Throwable) e);
            StringBuilder sbM5073n = li2.m5073n("<", str, " threw ");
            sbM5073n.append(e.getClass().getName());
            sbM5073n.append(">");
            return sbM5073n.toString();
        }
    }

    /* JADX INFO: renamed from: D */
    public static int m5148D(Object obj, nd2 nd2Var, byte[] bArr, int i, int i2, int i3, C0379ga c0379ga) throws f81 {
        jm1 jm1Var = (jm1) nd2Var;
        int i4 = c0379ga.f4411d + 1;
        c0379ga.f4411d = i4;
        if (i4 >= 100) {
            throw new f81("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iM4507F = jm1Var.m4507F(obj, bArr, i, i2, i3, c0379ga);
        c0379ga.f4411d--;
        c0379ga.f4410c = obj;
        return iM4507F;
    }

    /* JADX INFO: renamed from: E */
    public static int m5149E(Object obj, nd2 nd2Var, byte[] bArr, int i, int i2, C0379ga c0379ga) throws f81 {
        int iM5174s = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iM5174s = m5174s(i3, iM5174s, c0379ga, bArr);
            i3 = c0379ga.f4408a;
        }
        int i4 = iM5174s;
        if (i3 < 0 || i3 > i2 - i4) {
            throw f81.m2998g();
        }
        int i5 = c0379ga.f4411d + 1;
        c0379ga.f4411d = i5;
        if (i5 >= 100) {
            throw new f81("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i6 = i4 + i3;
        nd2Var.mo4527h(obj, bArr, i4, i6, c0379ga);
        c0379ga.f4411d--;
        c0379ga.f4410c = obj;
        return i6;
    }

    /* JADX INFO: renamed from: F */
    public static MappedByteBuffer m5150F(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: G */
    public static final j43 m5151G(final m42 m42Var) throws IOException {
        int iM5219g = m42Var.m5219g();
        if (iM5219g != 33639248) {
            throw new IOException("bad zip: expected " + m5179x(33639248) + " but was " + m5179x(iM5219g));
        }
        m42Var.skip(4L);
        short sM5231x = m42Var.m5231x();
        int i = sM5231x & 65535;
        if ((sM5231x & 1) != 0) {
            qm0.m6795e("unsupported zip: general purpose bit flag=".concat(m5179x(i)));
            return null;
        }
        int iM5231x = m42Var.m5231x() & 65535;
        int iM5231x2 = m42Var.m5231x() & 65535;
        int iM5231x3 = m42Var.m5231x() & 65535;
        long jM5219g = ((long) m42Var.m5219g()) & 4294967295L;
        final v52 v52Var = new v52();
        v52Var.f13167a = ((long) m42Var.m5219g()) & 4294967295L;
        final v52 v52Var2 = new v52();
        v52Var2.f13167a = ((long) m42Var.m5219g()) & 4294967295L;
        int iM5231x4 = m42Var.m5231x() & 65535;
        int iM5231x5 = m42Var.m5231x() & 65535;
        int iM5231x6 = m42Var.m5231x() & 65535;
        m42Var.skip(8L);
        final v52 v52Var3 = new v52();
        v52Var3.f13167a = ((long) m42Var.m5219g()) & 4294967295L;
        String strM5232y = m42Var.m5232y(iM5231x4);
        if (al2.m254I(strM5232y, (char) 0)) {
            qm0.m6795e("bad zip: filename contains 0x00");
            return null;
        }
        long j = v52Var2.f13167a == 4294967295L ? 8L : 0L;
        if (v52Var.f13167a == 4294967295L) {
            j += 8;
        }
        if (v52Var3.f13167a == 4294967295L) {
            j += 8;
        }
        final long j2 = j;
        final w52 w52Var = new w52();
        final w52 w52Var2 = new w52();
        final w52 w52Var3 = new w52();
        final t52 t52Var = new t52();
        m5152H(m42Var, iM5231x5, new ju0() { // from class: l43
            @Override // p000.ju0
            public final Object invoke(Object obj, Object obj2) throws IOException {
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                final m42 m42Var2 = m42Var;
                if (iIntValue == 1) {
                    t52 t52Var2 = t52Var;
                    if (t52Var2.f12256a) {
                        qm0.m6795e("bad zip: zip64 extra repeated");
                        return null;
                    }
                    t52Var2.f12256a = true;
                    if (jLongValue < j2) {
                        qm0.m6795e("bad zip: zip64 extra too short");
                        return null;
                    }
                    v52 v52Var4 = v52Var2;
                    long jM5230w = v52Var4.f13167a;
                    if (jM5230w == 4294967295L) {
                        jM5230w = m42Var2.m5230w();
                    }
                    v52Var4.f13167a = jM5230w;
                    v52 v52Var5 = v52Var;
                    v52Var5.f13167a = v52Var5.f13167a == 4294967295L ? m42Var2.m5230w() : 0L;
                    v52 v52Var6 = v52Var3;
                    v52Var6.f13167a = v52Var6.f13167a == 4294967295L ? m42Var2.m5230w() : 0L;
                } else if (iIntValue == 10) {
                    if (jLongValue < 4) {
                        qm0.m6795e("bad zip: NTFS extra too short");
                        return null;
                    }
                    m42Var2.skip(4L);
                    int i2 = (int) (jLongValue - 4);
                    final w52 w52Var4 = w52Var;
                    final w52 w52Var5 = w52Var2;
                    final w52 w52Var6 = w52Var3;
                    lt2.m5152H(m42Var2, i2, new ju0() { // from class: m43
                        @Override // p000.ju0
                        public final Object invoke(Object obj3, Object obj4) throws IOException {
                            int iIntValue2 = ((Integer) obj3).intValue();
                            long jLongValue2 = ((Long) obj4).longValue();
                            if (iIntValue2 == 1) {
                                w52 w52Var7 = w52Var4;
                                if (w52Var7.f13714a != null) {
                                    qm0.m6795e("bad zip: NTFS extra attribute tag 0x0001 repeated");
                                    return null;
                                }
                                if (jLongValue2 != 24) {
                                    qm0.m6795e("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                                    return null;
                                }
                                m42 m42Var3 = m42Var2;
                                w52Var7.f13714a = Long.valueOf(m42Var3.m5230w());
                                w52Var5.f13714a = Long.valueOf(m42Var3.m5230w());
                                w52Var6.f13714a = Long.valueOf(m42Var3.m5230w());
                            }
                            return fu2.f4218a;
                        }
                    });
                }
                return fu2.f4218a;
            }
        });
        if (j2 > 0 && !t52Var.f12256a) {
            qm0.m6795e("bad zip: zip64 extra required but absent");
            return null;
        }
        String strM5232y2 = m42Var.m5232y(iM5231x6);
        String str = hw1.f5262b;
        return new j43(di1.m2252r("/").m3905c(strM5232y), il2.m4148B(strM5232y, "/", false), strM5232y2, jM5219g, v52Var.f13167a, v52Var2.f13167a, iM5231x, v52Var3.f13167a, iM5231x3, iM5231x2, (Long) w52Var.f13714a, (Long) w52Var2.f13714a, (Long) w52Var3.f13714a, 57344);
    }

    /* JADX INFO: renamed from: H */
    public static final void m5152H(m42 m42Var, int i, ju0 ju0Var) throws IOException {
        C0802rj c0802rj = m42Var.f7630b;
        long j = i;
        while (j != 0) {
            if (j < 4) {
                qm0.m6795e("bad zip: truncated header in extra field");
                return;
            }
            int iM5231x = m42Var.m5231x() & 65535;
            long jM5231x = ((long) m42Var.m5231x()) & 65535;
            long j2 = j - 4;
            if (j2 < jM5231x) {
                qm0.m6795e("bad zip: truncated value in extra field");
                return;
            }
            m42Var.mo5226q(jM5231x);
            long j3 = c0802rj.f11564b;
            ju0Var.invoke(Integer.valueOf(iM5231x), Long.valueOf(jM5231x));
            long j4 = (c0802rj.f11564b + jM5231x) - j3;
            if (j4 < 0) {
                qm0.m6795e(hl0.m3740e(iM5231x, "unsupported zip: too many bytes processed for "));
                return;
            } else {
                if (j4 > 0) {
                    c0802rj.skip(j4);
                }
                j = j2 - jM5231x;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public static int m5153I(int i, byte[] bArr, int i2, int i3, C0379ga c0379ga) throws f81 {
        if ((i >>> 3) == 0) {
            throw f81.m2992a();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return m5177v(bArr, i2, c0379ga);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return m5175t(bArr, i2, c0379ga) + c0379ga.f4408a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw f81.m2992a();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = c0379ga.f4411d + 1;
        c0379ga.f4411d = i6;
        if (i6 >= 100) {
            throw new f81("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i7 = 0;
        while (i2 < i3) {
            i2 = m5175t(bArr, i2, c0379ga);
            i7 = c0379ga.f4408a;
            if (i7 == i5) {
                break;
            }
            i2 = m5153I(i7, bArr, i2, i3, c0379ga);
        }
        c0379ga.f4411d--;
        if (i2 > i3 || i7 != i5) {
            throw f81.m2997f();
        }
        return i2;
    }

    /* JADX INFO: renamed from: J */
    public static int m5154J(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: M */
    public static void m5155M(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(li2.m5068i(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        mb1.m5315w(classCastException, lt2.class.getName());
        throw classCastException;
    }

    /* JADX INFO: renamed from: N */
    public static void m5156N(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    /* JADX INFO: renamed from: O */
    public static vc3 m5157O(AbstractC0527kc abstractC0527kc, String str) {
        do0.m2306i(abstractC0527kc);
        if (abstractC0527kc instanceof bz0) {
            bz0 bz0Var = (bz0) abstractC0527kc;
            return new vc3(bz0Var.f1503a, bz0Var.f1504b, "google.com", null, null, str, null, null);
        }
        if (abstractC0527kc instanceof wi0) {
            return new vc3(null, ((wi0) abstractC0527kc).f13905a, "facebook.com", null, null, str, null, null);
        }
        if (abstractC0527kc instanceof kt2) {
            kt2 kt2Var = (kt2) abstractC0527kc;
            return new vc3(null, kt2Var.f6945a, "twitter.com", kt2Var.f6946b, null, str, null, null);
        }
        if (abstractC0527kc instanceof tx0) {
            return new vc3(null, ((tx0) abstractC0527kc).f12561a, "github.com", null, null, str, null, null);
        }
        if (abstractC0527kc instanceof ky1) {
            return new vc3(null, null, "playgames.google.com", null, ((ky1) abstractC0527kc).f6998a, str, null, null);
        }
        if (!(abstractC0527kc instanceof wh3)) {
            pt1.m6581o("Unsupported credential type.");
            return null;
        }
        wh3 wh3Var = (wh3) abstractC0527kc;
        vc3 vc3Var = wh3Var.f13899d;
        return vc3Var != null ? vc3Var : new vc3(wh3Var.f13897b, wh3Var.f13898c, wh3Var.f13896a, wh3Var.f13901f, null, str, wh3Var.f13900e, wh3Var.f13902m);
    }

    /* JADX INFO: renamed from: P */
    public static boolean m5158P(byte b) {
        return b > -65;
    }

    /* JADX INFO: renamed from: c */
    public static final if2 m5159c(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new if2(matcher, charSequence);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0063->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0080 -> B:25:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0083 -> B:25:0x0063). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: d */
    public static final Object m5160d(List list, x20 x20Var, AbstractC0704ox abstractC0704ox) throws Throwable {
        l20 l20Var;
        List list2;
        w52 w52Var;
        Iterator it;
        Throwable th;
        vt0 vt0Var;
        if (abstractC0704ox instanceof l20) {
            l20Var = (l20) abstractC0704ox;
            int i = l20Var.f7032d;
            if ((i & Integer.MIN_VALUE) != 0) {
                l20Var.f7032d = i - Integer.MIN_VALUE;
            } else {
                l20Var = new l20(abstractC0704ox);
            }
        } else {
            l20Var = new l20(abstractC0704ox);
        }
        Object obj = l20Var.f7031c;
        int i2 = l20Var.f7032d;
        Object obj2 = EnumC0475iy.f5865a;
        if (i2 != 0) {
            if (i2 == 1) {
                list2 = (List) l20Var.f7029a;
                iw2.m4236H(obj);
            } else {
                if (i2 != 2) {
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = l20Var.f7030b;
                w52Var = (w52) l20Var.f7029a;
                try {
                    iw2.m4236H(obj);
                } catch (Throwable th2) {
                    Object obj3 = w52Var.f13714a;
                    if (obj3 == null) {
                        w52Var.f13714a = th2;
                    } else {
                        r43.m6894b((Throwable) obj3, th2);
                    }
                }
            }
            while (it.hasNext()) {
                vt0Var = (vt0) it.next();
                l20Var.f7029a = w52Var;
                l20Var.f7030b = it;
                l20Var.f7032d = 2;
                if (vt0Var.invoke(l20Var) == obj2) {
                    return obj2;
                }
            }
            th = (Throwable) w52Var.f13714a;
            if (th == null) {
                return fu2.f4218a;
            }
            throw th;
        }
        iw2.m4236H(obj);
        ArrayList arrayList = new ArrayList();
        n20 n20Var = new n20(list, arrayList, null);
        l20Var.f7029a = arrayList;
        l20Var.f7032d = 1;
        if (x20Var.m8445a(n20Var, l20Var) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        w52Var = new w52();
        it = list2.iterator();
        while (it.hasNext()) {
            vt0Var = (vt0) it.next();
            l20Var.f7029a = w52Var;
            l20Var.f7030b = it;
            l20Var.f7032d = 2;
            if (vt0Var.invoke(l20Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) w52Var.f13714a;
        if (th == null) {
            return fu2.f4218a;
        }
        throw th;
    }

    /* JADX INFO: renamed from: f */
    public static final void m5161f(oz2 oz2Var, ev1 ev1Var, jc1 jc1Var) {
        AutoCloseable autoCloseable;
        ev1Var.getClass();
        jc1Var.getClass();
        pz2 pz2Var = oz2Var.f10037a;
        if (pz2Var != null) {
            synchronized (pz2Var.f10603a) {
                autoCloseable = (AutoCloseable) pz2Var.f10604b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        kc2 kc2Var = (kc2) autoCloseable;
        if (kc2Var == null || kc2Var.f6729c) {
            return;
        }
        kc2Var.m4708g(ev1Var, jc1Var);
        wb1 wb1Var = jc1Var.f6123c;
        if (wb1Var == wb1.f13809b || wb1Var.compareTo(wb1.f13811d) >= 0) {
            ev1Var.m2827K();
        } else {
            jc1Var.m4445a(new l50(1, jc1Var, ev1Var));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m5162g(int i, Object obj) {
        if (obj == null || m5181z(i, obj)) {
            return;
        }
        m5155M(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:48:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:52:0x011c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX INFO: renamed from: h */
    public static final LinkedHashMap m5163h(ArrayList arrayList) {
        hw1 hw1Var;
        hw1 hw1Var2;
        String str = hw1.f5262b;
        hw1 hw1VarM2252r = di1.m2252r("/");
        wv1[] wv1VarArr = {new wv1(hw1VarM2252r, new j43(hw1VarM2252r, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(ui1.m7721R(1));
        ui1.m7723T(linkedHashMap, wv1VarArr);
        for (j43 j43Var : AbstractC0617ms.m5437W(arrayList, new kj2(19))) {
            if (((j43) linkedHashMap.put(j43Var.f6000a, j43Var)) == null) {
                while (true) {
                    hw1 hw1Var3 = j43Var.f6000a;
                    C0110cl c0110cl = hw1Var3.f5263a;
                    C0110cl c0110cl2 = AbstractC0088c.f1509d;
                    if (mb1.m5298b(c0110cl, c0110cl2)) {
                        hw1Var = null;
                        hw1Var2 = hw1Var;
                    } else {
                        C0110cl c0110cl3 = AbstractC0088c.f1506a;
                        if (mb1.m5298b(c0110cl, c0110cl3)) {
                            hw1Var = null;
                            hw1Var2 = hw1Var;
                        } else {
                            C0110cl c0110cl4 = AbstractC0088c.f1507b;
                            if (mb1.m5298b(c0110cl, c0110cl4)) {
                                hw1Var = null;
                                hw1Var2 = hw1Var;
                            } else {
                                C0110cl c0110cl5 = AbstractC0088c.f1510e;
                                c0110cl.getClass();
                                c0110cl5.getClass();
                                int iMo1437q = c0110cl.mo1437q();
                                byte[] bArr = c0110cl5.f1731a;
                                if (c0110cl.mo1443z(iMo1437q - bArr.length, c0110cl5, bArr.length) && (c0110cl.mo1437q() == 2 || c0110cl.mo1443z(c0110cl.mo1437q() - 3, c0110cl3, 1) || c0110cl.mo1443z(c0110cl.mo1437q() - 3, c0110cl4, 1))) {
                                    hw1Var = null;
                                    hw1Var2 = hw1Var;
                                } else {
                                    int iM1426y = C0110cl.m1426y(c0110cl, c0110cl3);
                                    if (iM1426y == -1) {
                                        iM1426y = C0110cl.m1426y(c0110cl, c0110cl4);
                                    }
                                    if (iM1426y == 2 && hw1Var3.m3906d() != null) {
                                        if (c0110cl.mo1437q() == 3) {
                                            hw1Var = null;
                                        } else {
                                            hw1Var = new hw1(C0110cl.m1424D(c0110cl, 0, 3, 1));
                                        }
                                        hw1Var2 = hw1Var;
                                    } else if (iM1426y == 1) {
                                        c0110cl4.getClass();
                                        if (c0110cl.mo1443z(0, c0110cl4, c0110cl4.mo1437q())) {
                                            hw1Var = null;
                                            hw1Var2 = hw1Var;
                                        } else {
                                            if (iM1426y == -1 || hw1Var3.m3906d() == null) {
                                                if (iM1426y == -1) {
                                                    hw1Var2 = new hw1(c0110cl2);
                                                } else if (iM1426y == 0) {
                                                    hw1Var = new hw1(C0110cl.m1424D(c0110cl, 0, 1, 1));
                                                } else {
                                                    hw1Var = new hw1(C0110cl.m1424D(c0110cl, 0, iM1426y, 1));
                                                }
                                            } else if (c0110cl.mo1437q() == 2) {
                                                hw1Var = null;
                                            } else {
                                                hw1Var = new hw1(C0110cl.m1424D(c0110cl, 0, 2, 1));
                                            }
                                            hw1Var2 = hw1Var;
                                        }
                                    } else if (iM1426y == -1) {
                                        if (iM1426y == -1) {
                                            hw1Var2 = new hw1(c0110cl2);
                                        } else {
                                            if (iM1426y == 0) {
                                                hw1Var = new hw1(C0110cl.m1424D(c0110cl, 0, 1, 1));
                                            } else {
                                                hw1Var = new hw1(C0110cl.m1424D(c0110cl, 0, iM1426y, 1));
                                            }
                                            hw1Var2 = hw1Var;
                                        }
                                    } else if (iM1426y == -1) {
                                        hw1Var2 = new hw1(c0110cl2);
                                    } else {
                                        if (iM1426y == 0) {
                                            hw1Var = new hw1(C0110cl.m1424D(c0110cl, 0, 1, 1));
                                        } else {
                                            hw1Var = new hw1(C0110cl.m1424D(c0110cl, 0, iM1426y, 1));
                                        }
                                        hw1Var2 = hw1Var;
                                    }
                                }
                            }
                        }
                    }
                    if (hw1Var2 == null) {
                        break;
                    }
                    j43 j43Var2 = (j43) linkedHashMap.get(hw1Var2);
                    if (j43Var2 != null) {
                        j43Var2.f6002c.add(hw1Var3);
                        break;
                    }
                    j43 j43Var3 = new j43(hw1Var2, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                    linkedHashMap.put(hw1Var2, j43Var3);
                    j43Var3.f6002c.add(hw1Var3);
                    j43Var = j43Var3;
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: i */
    public static void m5164i(int i) {
        if (2 > i || i >= 37) {
            StringBuilder sbM5072m = li2.m5072m("radix ", i, " was not in valid range ");
            sbM5072m.append(new t61(2, 36, 1));
            throw new IllegalArgumentException(sbM5072m.toString());
        }
    }

    /* JADX INFO: renamed from: j */
    public static C0570li m5165j(InterfaceC0533ki interfaceC0533ki, Drawable drawable, int i, int i2) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmap = null;
        } else {
            if (i != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i2 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i2 = current.getIntrinsicHeight();
                    }
                    Lock lock = js2.f6400d;
                    lock.lock();
                    Bitmap bitmapMo4791j = interfaceC0533ki.mo4791j(i, i2, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(bitmapMo4791j);
                        current.setBounds(0, 0, i, i2);
                        current.draw(canvas);
                        canvas.setBitmap(null);
                        lock.unlock();
                        bitmap = bitmapMo4791j;
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                    Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
                }
                z = true;
            } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            bitmap = null;
            z = true;
        }
        if (!z) {
            interfaceC0533ki = f7449a;
        }
        return C0570li.m5055d(interfaceC0533ki, bitmap);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m5166k(File file, Resources resources, int i) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i);
            try {
                boolean zM5167l = m5167l(file, inputStreamOpenRawResource);
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused) {
                    }
                }
                return zM5167l;
            } catch (Throwable th) {
                th = th;
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m5167l(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream2.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    }
                    fileOutputStream2.close();
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return true;
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public static int m5168m(byte[] bArr, int i, C0379ga c0379ga) throws f81 {
        int iM5175t = m5175t(bArr, i, c0379ga);
        int i2 = c0379ga.f4408a;
        if (i2 < 0) {
            throw f81.m2996e();
        }
        if (i2 > bArr.length - iM5175t) {
            throw f81.m2998g();
        }
        if (i2 == 0) {
            c0379ga.f4410c = AbstractC0074bl.f1327b;
            return iM5175t;
        }
        c0379ga.f4410c = AbstractC0074bl.m1078w(bArr, iM5175t, i2);
        return iM5175t + i2;
    }

    /* JADX INFO: renamed from: n */
    public static int m5169n(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: o */
    public static long m5170o(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: p */
    public static int m5171p(nd2 nd2Var, int i, byte[] bArr, int i2, int i3, x61 x61Var, C0379ga c0379ga) throws f81 {
        kw0 kw0VarMo4523d = nd2Var.mo4523d();
        nd2 nd2Var2 = nd2Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        C0379ga c0379ga2 = c0379ga;
        int iM5149E = m5149E(kw0VarMo4523d, nd2Var2, bArr2, i2, i4, c0379ga2);
        nd2Var2.mo4521b(kw0VarMo4523d);
        c0379ga2.f4410c = kw0VarMo4523d;
        x61Var.add(kw0VarMo4523d);
        while (iM5149E < i4) {
            C0379ga c0379ga3 = c0379ga2;
            int i5 = i4;
            int iM5175t = m5175t(bArr2, iM5149E, c0379ga3);
            if (i != c0379ga3.f4408a) {
                break;
            }
            byte[] bArr3 = bArr2;
            nd2 nd2Var3 = nd2Var2;
            kw0 kw0VarMo4523d2 = nd2Var3.mo4523d();
            iM5149E = m5149E(kw0VarMo4523d2, nd2Var3, bArr3, iM5175t, i5, c0379ga3);
            nd2Var2 = nd2Var3;
            bArr2 = bArr3;
            i4 = i5;
            c0379ga2 = c0379ga3;
            nd2Var2.mo4521b(kw0VarMo4523d2);
            c0379ga2.f4410c = kw0VarMo4523d2;
            x61Var.add(kw0VarMo4523d2);
        }
        return iM5149E;
    }

    /* JADX INFO: renamed from: q */
    public static int m5172q(byte[] bArr, int i, x61 x61Var, C0379ga c0379ga) throws f81 {
        o61 o61Var = (o61) x61Var;
        int iM5175t = m5175t(bArr, i, c0379ga);
        int i2 = c0379ga.f4408a;
        if (i2 < 0) {
            throw f81.m2996e();
        }
        if (i2 > bArr.length - iM5175t) {
            throw f81.m2998g();
        }
        int i3 = i2 + iM5175t;
        while (iM5175t < i3) {
            iM5175t = m5175t(bArr, iM5175t, c0379ga);
            o61Var.m5805d(c0379ga.f4408a);
        }
        if (iM5175t == i3) {
            return iM5175t;
        }
        throw f81.m2998g();
    }

    /* JADX INFO: renamed from: r */
    public static int m5173r(int i, byte[] bArr, int i2, int i3, ku2 ku2Var, C0379ga c0379ga) throws f81 {
        if ((i >>> 3) == 0) {
            throw f81.m2992a();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM5177v = m5177v(bArr, i2, c0379ga);
            ku2Var.m4875d(i, Long.valueOf(c0379ga.f4409b));
            return iM5177v;
        }
        if (i4 == 1) {
            ku2Var.m4875d(i, Long.valueOf(m5170o(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iM5175t = m5175t(bArr, i2, c0379ga);
            int i5 = c0379ga.f4408a;
            if (i5 < 0) {
                throw f81.m2996e();
            }
            if (i5 > bArr.length - iM5175t) {
                throw f81.m2998g();
            }
            if (i5 == 0) {
                ku2Var.m4875d(i, AbstractC0074bl.f1327b);
            } else {
                ku2Var.m4875d(i, AbstractC0074bl.m1078w(bArr, iM5175t, i5));
            }
            return iM5175t + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw f81.m2992a();
            }
            ku2Var.m4875d(i, Integer.valueOf(m5169n(bArr, i2)));
            return i2 + 4;
        }
        ku2 ku2VarM4872c = ku2.m4872c();
        int i6 = (i & (-8)) | 4;
        int i7 = c0379ga.f4411d + 1;
        c0379ga.f4411d = i7;
        if (i7 >= 100) {
            throw new f81("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i8 = 0;
        while (i2 < i3) {
            int iM5175t2 = m5175t(bArr, i2, c0379ga);
            i8 = c0379ga.f4408a;
            if (i8 == i6) {
                i2 = iM5175t2;
                break;
            }
            i2 = m5173r(i8, bArr, iM5175t2, i3, ku2VarM4872c, c0379ga);
        }
        c0379ga.f4411d--;
        if (i2 > i3 || i8 != i6) {
            throw f81.m2997f();
        }
        ku2Var.m4875d(i, ku2VarM4872c);
        return i2;
    }

    /* JADX INFO: renamed from: s */
    public static int m5174s(int i, int i2, C0379ga c0379ga, byte[] bArr) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            c0379ga.f4408a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            c0379ga.f4408a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            c0379ga.f4408a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            c0379ga.f4408a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                c0379ga.f4408a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: t */
    public static int m5175t(byte[] bArr, int i, C0379ga c0379ga) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m5174s(b, i2, c0379ga, bArr);
        }
        c0379ga.f4408a = b;
        return i2;
    }

    /* JADX INFO: renamed from: u */
    public static int m5176u(int i, byte[] bArr, int i2, int i3, x61 x61Var, C0379ga c0379ga) {
        o61 o61Var = (o61) x61Var;
        int iM5175t = m5175t(bArr, i2, c0379ga);
        o61Var.m5805d(c0379ga.f4408a);
        while (iM5175t < i3) {
            int iM5175t2 = m5175t(bArr, iM5175t, c0379ga);
            if (i != c0379ga.f4408a) {
                break;
            }
            iM5175t = m5175t(bArr, iM5175t2, c0379ga);
            o61Var.m5805d(c0379ga.f4408a);
        }
        return iM5175t;
    }

    /* JADX INFO: renamed from: v */
    public static int m5177v(byte[] bArr, int i, C0379ga c0379ga) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            c0379ga.f4409b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        c0379ga.f4409b = j2;
        return i3;
    }

    /* JADX INFO: renamed from: w */
    public static final boolean m5178w(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX INFO: renamed from: x */
    public static final String m5179x(int i) {
        m5164i(16);
        String string = Integer.toString(i, 16);
        string.getClass();
        return "0x".concat(string);
    }

    /* JADX INFO: renamed from: y */
    public static File m5180y(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, str + i);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m5181z(int i, Object obj) {
        int arity;
        if (obj instanceof mu0) {
            if (obj instanceof uu0) {
                arity = ((uu0) obj).getArity();
            } else if (obj instanceof tt0) {
                arity = 0;
            } else if (obj instanceof vt0) {
                arity = 1;
            } else if (obj instanceof ju0) {
                arity = 2;
            } else {
                arity = obj instanceof lu0 ? 3 : -1;
            }
            if (arity == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public void m5182K(jt1 jt1Var) {
        try {
            mo2391L(jt1Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            m5156N(th);
            AbstractC0694on.m6246n(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: L */
    public abstract void mo2391L(jt1 jt1Var);
}
