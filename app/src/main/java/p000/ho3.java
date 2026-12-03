package p000;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.os.Process;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.widget.TextView;
import com.aadil.virtual.R;
import java.io.Closeable;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class ho3 {

    /* JADX INFO: renamed from: a */
    public static final ji3 f5102a = new ji3("REMOVED_TASK", 5);

    /* JADX INFO: renamed from: b */
    public static final ji3 f5103b = new ji3("CLOSED_EMPTY", 5);

    /* JADX INFO: renamed from: c */
    public static final ji3 f5104c = new ji3("NULL", 5);

    /* JADX INFO: renamed from: d */
    public static final rj0 f5105d;

    /* JADX INFO: renamed from: e */
    public static final rj0[] f5106e;

    /* JADX INFO: renamed from: f */
    public static final byte[][] f5107f;

    /* JADX INFO: renamed from: g */
    public static Field f5108g;

    /* JADX INFO: renamed from: h */
    public static boolean f5109h;

    /* JADX INFO: renamed from: i */
    public static Class f5110i;

    /* JADX INFO: renamed from: j */
    public static boolean f5111j;

    /* JADX INFO: renamed from: k */
    public static Field f5112k;

    /* JADX INFO: renamed from: l */
    public static boolean f5113l;

    /* JADX INFO: renamed from: m */
    public static Field f5114m;

    /* JADX INFO: renamed from: n */
    public static boolean f5115n;

    static {
        rj0 rj0Var = new rj0("auth_blockstore", 3L);
        rj0 rj0Var2 = new rj0("blockstore_data_transfer", 1L);
        rj0 rj0Var3 = new rj0("blockstore_notify_app_restore", 1L);
        rj0 rj0Var4 = new rj0("blockstore_store_bytes_with_options", 2L);
        rj0 rj0Var5 = new rj0("blockstore_is_end_to_end_encryption_available", 1L);
        rj0 rj0Var6 = new rj0("blockstore_enable_cloud_backup", 1L);
        rj0 rj0Var7 = new rj0("blockstore_delete_bytes", 2L);
        rj0 rj0Var8 = new rj0("blockstore_retrieve_bytes_with_options", 3L);
        rj0 rj0Var9 = new rj0("auth_clear_restore_credential", 1L);
        f5105d = rj0Var9;
        f5106e = new rj0[]{rj0Var, rj0Var2, rj0Var3, rj0Var4, rj0Var5, rj0Var6, rj0Var7, rj0Var8, rj0Var9, new rj0("auth_create_restore_credential", 1L), new rj0("auth_get_restore_credential", 1L)};
        f5107f = new byte[][]{new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-32, -21, 122, 124, 59, 65, -72, -82, 22, 86, -29, -6, -15, -97, -60, 106, -38, 9, -115, -21, -100, 50, -79, -3, -122, 98, 5, 22, 95, 73, -72, 0}, new byte[]{95, -100, -107, -68, -93, 80, -116, 36, -79, -48, -79, 85, -100, -125, -17, 91, 4, 68, 92, -60, 88, 28, -114, -122, -40, 34, 78, -35, -48, -97, 17, 87}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}};
    }

    /* JADX INFO: renamed from: a */
    public static String m3797a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static int m3798b(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, AbstractC0978w9.m8198b(context)) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static final void m3799c(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                r43.m6894b(th, th2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static long[] m3800d(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    /* JADX INFO: renamed from: e */
    public static final String m3801e(int i, String str) {
        int i2 = (i + 1) / 2;
        return li2.m5068i(al2.m273b0(i2, str), "…", al2.m274c0(i - i2, str));
    }

    /* JADX INFO: renamed from: f */
    public static ColorStateList m3802f(Context context, s31 s31Var, int i) {
        int resourceId;
        ColorStateList colorStateListM1248m;
        TypedArray typedArray = (TypedArray) s31Var.f11802c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListM1248m = by0.m1248m(context, resourceId)) == null) ? s31Var.m7211v(i) : colorStateListM1248m;
    }

    /* JADX INFO: renamed from: g */
    public static ColorStateList m3803g(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList colorStateListM1248m;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListM1248m = by0.m1248m(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListM1248m;
    }

    /* JADX INFO: renamed from: h */
    public static int m3804h(Context context, TypedArray typedArray, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i2);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* JADX INFO: renamed from: i */
    public static int m3805i(Context context, int i) {
        if (i == 0) {
            return 0;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, j32.f5979s);
        TypedValue typedValue = new TypedValue();
        boolean value = typedArrayObtainStyledAttributes.getValue(4, typedValue);
        if (!value) {
            value = typedArrayObtainStyledAttributes.getValue(2, typedValue);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!value) {
            return 0;
        }
        int complexUnit = typedValue.getComplexUnit();
        int i2 = typedValue.data;
        return complexUnit == 2 ? Math.round(TypedValue.complexToFloat(i2) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(i2, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: j */
    public static boolean m3806j(int[][] iArr, int i) {
        if (i <= 255) {
            for (int[] iArr2 : iArr) {
                if (i <= iArr2[1]) {
                    int i2 = iArr2[0];
                    if (i >= i2 && (i - i2) % iArr2[2] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (iArr.length > 0 && i >= iArr[0][0]) {
            int length = iArr.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = ((length - i3) / 2) + i3;
                int[] iArr3 = iArr[i4];
                int i5 = iArr3[0];
                if (i5 > i || i > iArr3[1]) {
                    if (i < i5) {
                        length = i4;
                    } else {
                        i3 = i4 + 1;
                    }
                } else if ((i - i5) % iArr3[2] == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m3807k(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m3808l(lk0 lk0Var, C0383ge c0383ge) {
        if (lk0Var != null) {
            kk0 kk0Var = lk0Var.f7316a;
            if (lk0Var.f7318c.equals(c0383ge.f4452a)) {
                if (li2.m5061b(c0383ge.f4453b, 3) == (kk0Var.equals(kk0.ARRAY_CONTAINS) || kk0Var.equals(kk0.ARRAY_CONTAINS_ANY))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m3809m(yu1 yu1Var, C0383ge c0383ge) {
        nk0 nk0Var = yu1Var.f15131b;
        int i = yu1Var.f15130a;
        nk0 nk0Var2 = c0383ge.f4452a;
        int i2 = c0383ge.f4453b;
        if (nk0Var.equals(nk0Var2)) {
            return (li2.m5061b(i2, 1) && li2.m5061b(i, 1)) || (li2.m5061b(i2, 2) && li2.m5061b(i, 2));
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static final void m3810n(TextView textView, String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile("<\\s*(br|p|div|li|ul|ol|h[1-6])\\b", 66);
        patternCompile.getClass();
        if (!patternCompile.matcher(str).find()) {
            str = il2.m4151E(il2.m4151E(str, false, "\r\n", "\n"), false, "\n", "<br>");
        }
        textView.setText(Html.fromHtml(str, 63));
        textView.setLinkTextColor(textView.getContext().getColor(R.color.accent_text));
        textView.setTextIsSelectable(true);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX INFO: renamed from: o */
    public static int m3811o(int i) {
        char c;
        char[] cArr = cu2.f2635a;
        if (i < cArr.length && (c = cArr[i]) != 0) {
            return c;
        }
        int lowerCase = Character.toLowerCase(i);
        return lowerCase != i ? lowerCase : Character.toUpperCase(i);
    }

    /* JADX INFO: renamed from: p */
    public static String m3812p(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'A' && c <= 'Z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* JADX INFO: renamed from: q */
    public static void m3813q(Context context, String str, r70 r70Var, String str2, String str3) {
        String strConcat;
        context.getClass();
        str.getClass();
        r70Var.getClass();
        str3.getClass();
        File filesDir = context.getFilesDir();
        filesDir.getClass();
        File file = new File(filesDir, "dev");
        file.mkdirs();
        int iOrdinal = r70Var.ordinal();
        if (iOrdinal == 0) {
            strConcat = "none";
        } else if (iOrdinal == 1) {
            strConcat = "offset";
        } else if (iOrdinal != 2) {
            p41.m6402a();
            return;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            strConcat = "custom:".concat(str2);
        }
        yl0.m8886a0(new File(file, str.concat(".cfg")), strConcat + "\nactivity:" + al2.m275d0(str3).toString());
    }

    /* JADX INFO: renamed from: r */
    public static int m3814r(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 4;
        }
        if (i == 3) {
            return 5;
        }
        if (i != 4) {
            return i != 5 ? 0 : 7;
        }
        return 6;
    }

    /* JADX INFO: renamed from: s */
    public static em3 m3815s(dm3 dm3Var, Integer num) throws GeneralSecurityException {
        ma3 ma3Var;
        sa3 sa3VarM7230a;
        z42 z42Var;
        cm3 cm3Var = dm3Var.f3045a;
        if (cm3Var.equals(cm3.f1759g)) {
            byte[] bArrM3459a = gp3.m3459a(32);
            bArrM3459a[0] = (byte) (bArrM3459a[0] | 7);
            int i = bArrM3459a[31] & 63;
            bArrM3459a[31] = (byte) i;
            bArrM3459a[31] = (byte) (i | 128);
            z42Var = new z42(sa3.m7230a(bArrM3459a));
            sa3VarM7230a = sa3.m7230a(xx0.m8671A(bArrM3459a));
        } else {
            cm3 cm3Var2 = cm3.f1756d;
            boolean zEquals = cm3Var.equals(cm3Var2);
            cm3 cm3Var3 = cm3.f1758f;
            cm3 cm3Var4 = cm3.f1757e;
            if (!zEquals && cm3Var != cm3Var4 && cm3Var != cm3Var3) {
                if (cm3Var != cm3.f1760h) {
                    xv2.m8669l("Unknown KEM ID");
                    return null;
                }
                Provider providerM8829H = ye3.m8829H();
                if (providerM8829H == null) {
                    xv2.m8669l("Can't generate X-Wing key as Conscrypt is not available");
                    return null;
                }
                try {
                    if (KeyFactory.getInstance("XWING", providerM8829H).getKeySpec(KeyPairGenerator.getInstance("XWING", providerM8829H).generateKeyPair().getPublic(), bn3.class) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (Exception e) {
                    throw new GeneralSecurityException("Can't generate X-Wing key", e);
                }
            }
            byte[] bArr = dn3.f3066a;
            if (cm3Var == cm3Var2) {
                ma3Var = ma3.f7687a;
            } else if (cm3Var == cm3Var4) {
                ma3Var = ma3.f7688b;
            } else {
                if (cm3Var != cm3Var3) {
                    xv2.m8669l("Unrecognized NIST HPKE KEM identifier");
                    return null;
                }
                ma3Var = ma3.f7689c;
            }
            ECParameterSpec eCParameterSpecM2556l0 = e20.m2556l0(ma3Var);
            ja2 ja2Var = ja2.f6094q;
            List list = Collections.EMPTY_LIST;
            KeyPairGenerator keyPairGenerator = (KeyPairGenerator) ja2Var.m4424E("EC");
            keyPairGenerator.initialize(eCParameterSpecM2556l0);
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            ECPoint w = ((ECPublicKey) keyPairGenerateKeyPair.getPublic()).getW();
            EllipticCurve curve = e20.m2556l0(ma3Var).getCurve();
            sn3.m7333f(w, curve);
            int iBitLength = (sn3.m7331d(curve).subtract(BigInteger.ONE).bitLength() + 7) / 8;
            int i2 = iBitLength + 1;
            int i3 = iBitLength + iBitLength + 1;
            byte[] bArr2 = new byte[i3];
            byte[] bArrM6253u = AbstractC0694on.m6253u(w.getAffineX());
            byte[] bArrM6253u2 = AbstractC0694on.m6253u(w.getAffineY());
            int length = bArrM6253u2.length;
            System.arraycopy(bArrM6253u2, 0, bArr2, i3 - length, length);
            int length2 = bArrM6253u.length;
            System.arraycopy(bArrM6253u, 0, bArr2, i2 - length2, length2);
            bArr2[0] = 4;
            sa3VarM7230a = sa3.m7230a(bArr2);
            z42Var = new z42(sa3.m7230a(AbstractC0694on.m6254v(((ECPrivateKey) keyPairGenerateKeyPair.getPrivate()).getS(), dn3.m2289b(cm3Var))));
        }
        return em3.m2783Q(fm3.m3104P(dm3Var, sa3VarM7230a, num), z42Var);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    /* JADX INFO: renamed from: t */
    public static ArrayList m3816t(List list) {
        Parcelable bs2Var;
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qc3 qc3Var = (qc3) it.next();
            if (qc3Var == null) {
                bs2Var = null;
            } else if (TextUtils.isEmpty(qc3Var.f10855a)) {
                uc3 uc3Var = qc3Var.f10859e;
                if (uc3Var != null) {
                    bs2Var = new bs2(qc3Var.f10856b, qc3Var.f10857c, qc3Var.f10858d, uc3Var);
                } else {
                    bs2Var = null;
                }
            } else {
                String str = qc3Var.f10856b;
                String str2 = qc3Var.f10857c;
                long j = qc3Var.f10858d;
                String str3 = qc3Var.f10855a;
                do0.m2304g(str3);
                bs2Var = new hx1(str, str2, j, str3);
            }
            if (bs2Var != null) {
                arrayList.add(bs2Var);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: u */
    public static void m3817u(long[] jArr, long[] jArr2, int i) {
        for (int i2 = 0; i2 < 10; i2++) {
            int i3 = (int) jArr[i2];
            int i4 = (-i) & (((int) jArr2[i2]) ^ i3);
            jArr[i2] = i3 ^ i4;
            jArr2[i2] = i4 ^ ((int) jArr2[i2]);
        }
    }
}
