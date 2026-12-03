package p000;

import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public abstract class f40 {

    /* JADX INFO: renamed from: a */
    public static final uw2 f3758a = new uw2(3);

    /* JADX INFO: renamed from: b */
    public static final uw2 f3759b = new uw2(4);

    /* JADX INFO: renamed from: c */
    public static final uw2 f3760c = new uw2(5);

    /* JADX INFO: renamed from: d */
    public static final uw2 f3761d = new uw2(6);

    /* JADX INFO: renamed from: e */
    public static final uw2 f3762e = new uw2(7);

    /* JADX INFO: renamed from: f */
    public static final uw2 f3763f = new uw2(8);

    /* JADX INFO: renamed from: g */
    public static final uw2 f3764g = new uw2(1);

    /* JADX INFO: renamed from: h */
    public static final uw2 f3765h = new uw2(9);

    /* JADX INFO: renamed from: i */
    public static final uw2 f3766i = new uw2(2);

    /* JADX INFO: renamed from: j */
    public static final uw2 f3767j = new uw2(10);

    /* JADX INFO: renamed from: k */
    public static final w11 f3768k = new w11(20);

    /* JADX INFO: renamed from: l */
    public static final byte[] f3769l = {48, 49, 53, 0};

    /* JADX INFO: renamed from: m */
    public static final byte[] f3770m = {48, 49, 48, 0};

    /* JADX INFO: renamed from: n */
    public static final byte[] f3771n = {48, 48, 57, 0};

    /* JADX INFO: renamed from: o */
    public static final byte[] f3772o = {48, 48, 53, 0};

    /* JADX INFO: renamed from: p */
    public static final byte[] f3773p = {48, 48, 49, 0};

    /* JADX INFO: renamed from: q */
    public static final byte[] f3774q = {48, 48, 49, 0};

    /* JADX INFO: renamed from: r */
    public static final byte[] f3775r = {48, 48, 50, 0};

    /* JADX INFO: renamed from: A */
    public static void m2900A(Parcel parcel, int i, byte[] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                m2915V(parcel, i, 0);
            }
        } else {
            int iM2916W = m2916W(parcel, i);
            parcel.writeByteArray(bArr);
            m2926d0(parcel, iM2916W);
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m2901D(Parcel parcel, int i, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iM2916W = m2916W(parcel, i);
        parcel.writeStrongBinder(iBinder);
        m2926d0(parcel, iM2916W);
    }

    /* JADX INFO: renamed from: G */
    public static void m2902G(Parcel parcel, int i, Long l) {
        if (l == null) {
            return;
        }
        m2915V(parcel, i, 8);
        parcel.writeLong(l.longValue());
    }

    /* JADX INFO: renamed from: H */
    public static void m2903H(Parcel parcel, int i, Parcelable parcelable, int i2, boolean z) {
        if (parcelable == null) {
            if (z) {
                m2915V(parcel, i, 0);
            }
        } else {
            int iM2916W = m2916W(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            m2926d0(parcel, iM2916W);
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m2904I(Parcel parcel, int i, String str, boolean z) {
        if (str == null) {
            if (z) {
                m2915V(parcel, i, 0);
            }
        } else {
            int iM2916W = m2916W(parcel, i);
            parcel.writeString(str);
            m2926d0(parcel, iM2916W);
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m2905K(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int iM2916W = m2916W(parcel, i);
        parcel.writeStringList(list);
        m2926d0(parcel, iM2916W);
    }

    /* JADX INFO: renamed from: L */
    public static void m2906L(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int iM2916W = m2916W(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        m2926d0(parcel, iM2916W);
    }

    /* JADX INFO: renamed from: M */
    public static void m2907M(Parcel parcel, int i, List list, boolean z) {
        if (list == null) {
            if (z) {
                m2915V(parcel, i, 0);
                return;
            }
            return;
        }
        int iM2916W = m2916W(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        m2926d0(parcel, iM2916W);
    }

    /* JADX INFO: renamed from: N */
    public static void m2908N(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                oe3Var.mo4734h0(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int iNumberOfLeadingZeros = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2)) * 9)) >>> 6;
        }
        oe3Var.mo4733g0(iNumberOfLeadingZeros);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            oe3Var.mo4735i0((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m2909O(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4732f0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int iNumberOfLeadingZeros = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
        }
        oe3Var.mo4733g0(iNumberOfLeadingZeros);
        while (i2 < list.size()) {
            oe3Var.mo4733g0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m2910P(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4734h0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int iNumberOfLeadingZeros = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i3)).longValue()) * 9)) >>> 6;
        }
        oe3Var.mo4733g0(iNumberOfLeadingZeros);
        while (i2 < list.size()) {
            oe3Var.mo4735i0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m2911Q(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: R */
    public static int m2912R(int i, bd3 bd3Var, fe3 fe3Var) {
        int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i << 3) * 9)) >>> 6;
        return iNumberOfLeadingZeros + iNumberOfLeadingZeros + bd3Var.mo1021c(fe3Var);
    }

    /* JADX INFO: renamed from: T */
    public static String m2913T(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (byte b : bArr) {
            sb.append("0123456789abcdef".charAt((b & 255) >> 4));
            sb.append("0123456789abcdef".charAt(b & 15));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: U */
    public static sa3 m2914U(pg3 pg3Var, Integer num) throws GeneralSecurityException {
        if (pg3Var == pg3.f10319e) {
            if (num == null) {
                return po3.f10427a;
            }
            xv2.m8669l("RAW output prefix type cannot have an id requirement");
            return null;
        }
        if (num == null) {
            throw new GeneralSecurityException(hl0.m3742g("idRequirement must be non-null for ", String.valueOf(pg3Var), " type"));
        }
        if (pg3Var == pg3.f10317c) {
            return po3.m6555b(num.intValue());
        }
        if (pg3Var == pg3.f10318d || pg3Var == pg3.f10320f) {
            return po3.m6554a(num.intValue());
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(pg3Var)));
    }

    /* JADX INFO: renamed from: V */
    public static void m2915V(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    /* JADX INFO: renamed from: W */
    public static int m2916W(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX INFO: renamed from: X */
    public static int m2917X(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iNumberOfLeadingZeros = 0;
        for (int i = 0; i < size; i++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
        }
        return iNumberOfLeadingZeros;
    }

    /* JADX INFO: renamed from: Z */
    public static mg3 m2918Z(int i) {
        int i2 = i - 2;
        if (i2 == 0) {
            return mg3.f7772c;
        }
        if (i2 == 1) {
            return mg3.f7773d;
        }
        if (i2 == 2) {
            return mg3.f7774e;
        }
        if (i2 == 3) {
            return mg3.f7775f;
        }
        if (i2 == 4) {
            return mg3.f7776m;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(Integer.toString(i2)));
    }

    /* JADX INFO: renamed from: a */
    public static C0581lt m2919a() {
        C0581lt c0581lt = new C0581lt(true);
        c0581lt.m6718z(null);
        return c0581lt;
    }

    /* JADX INFO: renamed from: a0 */
    public static byte[] m2920a0(String str) {
        if ((str.length() & 1) != 0) {
            pt1.m6581o("Expected a string of even length");
            return null;
        }
        int length = str.length() >> 1;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i + i;
            int iDigit = Character.digit(str.charAt(i2), 16);
            int iDigit2 = Character.digit(str.charAt(i2 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                pt1.m6581o("input is not hexadecimal");
                return null;
            }
            bArr[i] = (byte) ((iDigit * 16) + iDigit2);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static long m2921b(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j2, m2923c(j2, j)));
        return j2;
    }

    /* JADX INFO: renamed from: b0 */
    public static int m2922b0(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((li2.m5062c(i << 3, 9, 352) >>> 6) + 4) * size;
    }

    /* JADX INFO: renamed from: c */
    public static long m2923c(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    /* JADX INFO: renamed from: c0 */
    public static pg3 m2924c0(int i) {
        int i2 = i - 2;
        if (i2 == 0) {
            return pg3.f10316b;
        }
        if (i2 == 1) {
            return pg3.f10317c;
        }
        if (i2 == 2) {
            return pg3.f10318d;
        }
        if (i2 == 3) {
            return pg3.f10319e;
        }
        if (i2 == 4) {
            return pg3.f10320f;
        }
        if (i2 == 5) {
            return pg3.f10321g;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(Integer.toString(i2)));
    }

    /* JADX INFO: renamed from: d */
    public static void m2925d(String str, boolean z) {
        if (z) {
            return;
        }
        pt1.m6581o(str);
    }

    /* JADX INFO: renamed from: d0 */
    public static void m2926d0(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    /* JADX INFO: renamed from: e */
    public static void m2927e(Object obj) {
        m2929f(obj, "Argument must not be null");
    }

    /* JADX INFO: renamed from: e0 */
    public static int m2928e0(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((li2.m5062c(i << 3, 9, 352) >>> 6) + 8) * size;
    }

    /* JADX INFO: renamed from: f */
    public static void m2929f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0933v1.m7865l(str);
    }

    /* JADX INFO: renamed from: f0 */
    public static int m2930f0(mg3 mg3Var) {
        if (mg3Var == mg3.f7772c) {
            return 2;
        }
        if (mg3Var == mg3.f7773d) {
            return 3;
        }
        if (mg3Var == mg3.f7774e) {
            return 4;
        }
        if (mg3Var == mg3.f7775f) {
            return 5;
        }
        if (mg3Var == mg3.f7776m) {
            return 6;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(mg3Var.f7790b));
    }

    /* JADX INFO: renamed from: g0 */
    public static int m2931g0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iNumberOfLeadingZeros = 0;
        for (int i = 0; i < size; i++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
        }
        return iNumberOfLeadingZeros;
    }

    /* JADX INFO: renamed from: h0 */
    public static int m2932h0(pg3 pg3Var) throws GeneralSecurityException {
        if (pg3Var.equals(pg3.f10316b)) {
            return 2;
        }
        if (pg3Var == pg3.f10317c) {
            return 3;
        }
        if (pg3Var == pg3.f10318d) {
            return 4;
        }
        if (pg3Var == pg3.f10319e) {
            return 5;
        }
        if (pg3Var == pg3.f10320f) {
            return 6;
        }
        if (pg3Var == pg3.f10321g) {
            return 7;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(pg3Var)));
    }

    /* JADX INFO: renamed from: i0 */
    public static int m2933i0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iNumberOfLeadingZeros = 0;
        for (int i = 0; i < size; i++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
        }
        return iNumberOfLeadingZeros;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public static final Object m2934j(so0 so0Var, AbstractC0704ox abstractC0704ox) {
        ep0 ep0Var;
        w52 w52Var;
        C0442i e;
        f30 f30Var;
        if (abstractC0704ox instanceof ep0) {
            ep0Var = (ep0) abstractC0704ox;
            int i = ep0Var.f3604d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ep0Var.f3604d = i - Integer.MIN_VALUE;
            } else {
                ep0Var = new ep0(abstractC0704ox);
            }
        } else {
            ep0Var = new ep0(abstractC0704ox);
        }
        Object obj = ep0Var.f3603c;
        int i2 = ep0Var.f3604d;
        if (i2 == 0) {
            iw2.m4236H(obj);
            w52Var = new w52();
            f30 f30Var2 = new f30(w52Var, 2);
            try {
                ep0Var.f3601a = w52Var;
                ep0Var.f3602b = f30Var2;
                ep0Var.f3604d = 1;
                Object objMo822t = so0Var.mo822t(f30Var2, ep0Var);
                Object obj2 = EnumC0475iy.f5865a;
                if (objMo822t == obj2) {
                    return obj2;
                }
            } catch (C0442i e2) {
                e = e2;
                f30Var = f30Var2;
                if (e.f5299a == f30Var) {
                    throw e;
                }
                ay0.m754l(ep0Var.getContext());
            }
        } else {
            if (i2 != 1) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f30Var = ep0Var.f3602b;
            w52Var = ep0Var.f3601a;
            try {
                iw2.m4236H(obj);
            } catch (C0442i e3) {
                e = e3;
                if (e.f5299a == f30Var) {
                    throw e;
                }
                ay0.m754l(ep0Var.getContext());
            }
        }
        return w52Var.f13714a;
    }

    /* JADX INFO: renamed from: j0 */
    public static int m2935j0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM5062c = 0;
        for (int i = 0; i < size; i++) {
            int iIntValue = ((Integer) list.get(i)).intValue();
            iM5062c += li2.m5062c((iIntValue >> 31) ^ (iIntValue + iIntValue), 9, 352) >>> 6;
        }
        return iM5062c;
    }

    /* JADX INFO: renamed from: k0 */
    public static int m2936k0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iNumberOfLeadingZeros = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue >> 63) ^ (jLongValue + jLongValue)) * 9)) >>> 6;
        }
        return iNumberOfLeadingZeros;
    }

    /* JADX INFO: renamed from: l */
    public static final String m2937l(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: l0 */
    public static int m2938l0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iNumberOfLeadingZeros = 0;
        for (int i = 0; i < size; i++) {
            iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
        }
        return iNumberOfLeadingZeros;
    }

    /* JADX INFO: renamed from: m0 */
    public static int m2939m0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iNumberOfLeadingZeros = 0;
        for (int i = 0; i < size; i++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
        }
        return iNumberOfLeadingZeros;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: n0 */
    public static void m2940n0(Object obj, Object obj2) {
        qd3 qd3Var = (qd3) obj;
        ke3 ke3Var = qd3Var.zzc;
        ke3 ke3Var2 = ((qd3) obj2).zzc;
        ke3 ke3Var3 = ke3.f6753f;
        if (!ke3Var3.equals(ke3Var2)) {
            if (ke3Var3.equals(ke3Var)) {
                int i = ke3Var.f6754a + ke3Var2.f6754a;
                int[] iArrCopyOf = Arrays.copyOf(ke3Var.f6755b, i);
                System.arraycopy(ke3Var2.f6755b, 0, iArrCopyOf, ke3Var.f6754a, ke3Var2.f6754a);
                Object[] objArrCopyOf = Arrays.copyOf(ke3Var.f6756c, i);
                System.arraycopy(ke3Var2.f6756c, 0, objArrCopyOf, ke3Var.f6754a, ke3Var2.f6754a);
                ke3Var = new ke3(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                ke3Var.getClass();
                if (!ke3Var2.equals(ke3Var3)) {
                    if (!ke3Var.f6758e) {
                        pt1.m6570b();
                        return;
                    }
                    int i2 = ke3Var.f6754a + ke3Var2.f6754a;
                    ke3Var.m4742e(i2);
                    System.arraycopy(ke3Var2.f6755b, 0, ke3Var.f6755b, ke3Var.f6754a, ke3Var2.f6754a);
                    System.arraycopy(ke3Var2.f6756c, 0, ke3Var.f6756c, ke3Var.f6754a, ke3Var2.f6754a);
                    ke3Var.f6754a = i2;
                }
            }
        }
        qd3Var.zzc = ke3Var;
    }

    /* JADX INFO: renamed from: o */
    public static void m2941o(View view, int i, int i2, int i3, int i4) {
        view.getMeasuredWidth();
        view.getMeasuredHeight();
        yx0.m8972m();
        if (view.getVisibility() == 8) {
            i = 0;
            i2 = 0;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(i, i3), View.MeasureSpec.makeMeasureSpec(i2, i4));
        view.getMeasuredWidth();
        view.getMeasuredHeight();
        yx0.m8972m();
    }

    /* JADX INFO: renamed from: o0 */
    public static void m2942o0(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4722U(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        oe3Var.mo4733g0(i3);
        while (i2 < list.size()) {
            oe3Var.mo4721R(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m2943p(View view, int i, int i2) {
        m2941o(view, i, i2, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: p0 */
    public static void m2944p0(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4726Z(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        oe3Var.mo4733g0(i3);
        while (i2 < list.size()) {
            oe3Var.mo4727a0(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public static void m2945q0(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4728b0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int iNumberOfLeadingZeros = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
        }
        oe3Var.mo4733g0(iNumberOfLeadingZeros);
        while (i2 < list.size()) {
            oe3Var.mo4729c0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: r0 */
    public static void m2946r0(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4724X(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        oe3Var.mo4733g0(i3);
        while (i2 < list.size()) {
            oe3Var.mo4725Y(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: s */
    public static final Object m2947s(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    /* JADX INFO: renamed from: s0 */
    public static void m2948s0(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4726Z(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        oe3Var.mo4733g0(i3);
        while (i2 < list.size()) {
            oe3Var.mo4727a0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m2949t(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                AbstractC0694on.m6246n(new IllegalStateException(ky2.m4902c("More produced than requested: ", j3)));
                j3 = 0;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
    }

    /* JADX INFO: renamed from: t0 */
    public static void m2950t0(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4724X(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        oe3Var.mo4733g0(i3);
        while (i2 < list.size()) {
            oe3Var.mo4725Y(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    /* JADX INFO: renamed from: u0 */
    public static void m2951u0(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4728b0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int iNumberOfLeadingZeros = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
        }
        oe3Var.mo4733g0(iNumberOfLeadingZeros);
        while (i2 < list.size()) {
            oe3Var.mo4729c0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    /* JADX INFO: renamed from: v */
    public static final int m2952v(ge2 ge2Var, int i) {
        int i2;
        int[] iArr = ge2Var.f4458f;
        int i3 = i + 1;
        int length = ge2Var.f4457e.length;
        iArr.getClass();
        int i4 = length - 1;
        int i5 = 0;
        while (i5 <= i4) {
            i2 = (i5 + i4) >>> 1;
            int i6 = iArr[i2];
            if (i6 < i3) {
                i5 = i2 + 1;
            } else {
                if (i6 <= i3) {
                    if (i2 >= 0) {
                        return i2;
                    }
                    return ~i2;
                }
                i4 = i2 - 1;
            }
        }
        i2 = (-i5) - 1;
        if (i2 >= 0) {
            return i2;
        }
        return ~i2;
    }

    /* JADX INFO: renamed from: v0 */
    public static void m2953v0(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4734h0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int iNumberOfLeadingZeros = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i3)).longValue()) * 9)) >>> 6;
        }
        oe3Var.mo4733g0(iNumberOfLeadingZeros);
        while (i2 < list.size()) {
            oe3Var.mo4735i0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: w */
    public static o51 m2954w(int i, zi0 zi0Var) {
        return new o51(new oy1(i), zi0Var, f3768k, 25, false);
    }

    /* JADX INFO: renamed from: w0 */
    public static void m2955w0(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4724X(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        oe3Var.mo4733g0(i3);
        while (i2 < list.size()) {
            oe3Var.mo4725Y(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static final String m2956x(InterfaceC0659nx interfaceC0659nx) {
        Object e92Var;
        if (interfaceC0659nx instanceof fa0) {
            return ((fa0) interfaceC0659nx).toString();
        }
        try {
            e92Var = interfaceC0659nx + '@' + m2937l(interfaceC0659nx);
        } catch (Throwable th) {
            e92Var = new e92(th);
        }
        if (f92.m3010a(e92Var) != null) {
            e92Var = interfaceC0659nx.getClass().getName() + '@' + m2937l(interfaceC0659nx);
        }
        return (String) e92Var;
    }

    /* JADX INFO: renamed from: x0 */
    public static void m2957x0(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                oe3Var.mo4726Z(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        oe3Var.mo4733g0(i3);
        while (i2 < list.size()) {
            oe3Var.mo4727a0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    /* JADX INFO: renamed from: y0 */
    public static void m2958y0(int i, List list, wz1 wz1Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        oe3 oe3Var = (oe3) wz1Var.f14159b;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                oe3Var.mo4732f0(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        oe3Var.mo4731e0(i, 2);
        int iM5062c = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iM5062c += li2.m5062c((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2), 9, 352) >>> 6;
        }
        oe3Var.mo4733g0(iM5062c);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            oe3Var.mo4733g0((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m2959z(Parcel parcel, int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iM2916W = m2916W(parcel, i);
        parcel.writeBundle(bundle);
        m2926d0(parcel, iM2916W);
    }

    /* JADX INFO: renamed from: B */
    public abstract void mo2960B(AbstractC0074bl abstractC0074bl);

    /* JADX INFO: renamed from: C */
    public abstract void mo2961C(double d);

    /* JADX INFO: renamed from: E */
    public abstract void mo2962E();

    /* JADX INFO: renamed from: F */
    public abstract void mo2963F(long j);

    /* JADX INFO: renamed from: J */
    public abstract void mo2964J(String str);

    /* JADX INFO: renamed from: S */
    public abstract Task mo1355S(String str);

    /* JADX INFO: renamed from: Y */
    public Task m2965Y(FirebaseAuth firebaseAuth, String str, RecaptchaAction recaptchaAction) {
        ry0 ry0Var;
        boolean z;
        String str2;
        s82 s82Var = new s82(this);
        synchronized (firebaseAuth) {
            ry0Var = firebaseAuth.f2401j;
        }
        if (ry0Var != null) {
            synchronized (ry0Var.f11742b) {
                try {
                    oc3 oc3Var = (oc3) ry0Var.f11745e;
                    z = false;
                    if (oc3Var != null) {
                        do0.m2304g("EMAIL_PASSWORD_PROVIDER");
                        ad3 ad3Var = oc3Var.f8940b;
                        if (ad3Var != null && !ad3Var.isEmpty()) {
                            ad3 ad3Var2 = oc3Var.f8940b;
                            int i = ad3Var2.f198d;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= i) {
                                    str2 = null;
                                    break;
                                }
                                jc3 jc3Var = (jc3) ad3Var2.get(i2);
                                String str3 = jc3Var.f6132b;
                                String str4 = jc3Var.f6131a;
                                if (str3 != null && str4 != null && str4.equals("EMAIL_PASSWORD_PROVIDER")) {
                                    str2 = jc3Var.f6132b;
                                    break;
                                }
                                i2++;
                            }
                        } else {
                            str2 = null;
                            break;
                        }
                        if (str2 != null && (str2.equals("ENFORCE") || str2.equals("AUDIT"))) {
                            z = true;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                return ry0Var.m7150i(str, Boolean.FALSE, recaptchaAction).continueWithTask(s82Var).continueWithTask(new ya3(str, ry0Var, recaptchaAction, s82Var));
            }
        }
        return mo1355S(null).continueWithTask(new ya3(recaptchaAction, firebaseAuth, str, s82Var));
    }

    /* JADX INFO: renamed from: g */
    public abstract do0 mo2966g(s31 s31Var);

    /* JADX INFO: renamed from: h */
    public abstract String mo1223h(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: i */
    public abstract int mo1224i(String str, byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: k */
    public abstract AbstractC0694on mo2967k();

    /* JADX INFO: renamed from: m */
    public abstract ScheduledExecutorService mo2968m();

    /* JADX INFO: renamed from: n */
    public abstract fo2 mo2969n();

    /* JADX INFO: renamed from: q */
    public abstract void mo2970q(int i);

    /* JADX INFO: renamed from: r */
    public abstract void mo2971r(Typeface typeface, boolean z);

    /* JADX INFO: renamed from: u */
    public abstract void mo2972u();

    /* JADX INFO: renamed from: y */
    public abstract void mo2973y(EnumC0254cw enumC0254cw, se1 se1Var);
}
