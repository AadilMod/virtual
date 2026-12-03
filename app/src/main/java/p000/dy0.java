package p000;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.window.BackEvent;
import com.aadil.virtual.R;
import com.aadil.virtual.helper.NativeBridge;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class dy0 {

    /* JADX INFO: renamed from: a */
    public static final ji3 f3232a = new ji3("CLOSED", 5);

    /* JADX INFO: renamed from: b */
    public static final ji3 f3233b = new ji3("COMPLETING_ALREADY", 5);

    /* JADX INFO: renamed from: c */
    public static final ji3 f3234c = new ji3("COMPLETING_WAITING_CHILDREN", 5);

    /* JADX INFO: renamed from: d */
    public static final ji3 f3235d = new ji3("COMPLETING_RETRY", 5);

    /* JADX INFO: renamed from: e */
    public static final ji3 f3236e = new ji3("TOO_LATE_TO_CANCEL", 5);

    /* JADX INFO: renamed from: f */
    public static final ji3 f3237f = new ji3("SEALED", 5);

    /* JADX INFO: renamed from: g */
    public static final bf0 f3238g = new bf0(false);

    /* JADX INFO: renamed from: h */
    public static final bf0 f3239h = new bf0(true);

    /* JADX INFO: renamed from: i */
    public static final int[] f3240i = {R.attr.colorPrimary};

    /* JADX INFO: renamed from: j */
    public static final int[] f3241j = {R.attr.colorPrimaryVariant};

    /* JADX INFO: renamed from: k */
    public static final so3 f3242k;

    /* JADX INFO: renamed from: l */
    public static final qo3 f3243l;

    /* JADX INFO: renamed from: m */
    public static final ao3 f3244m;

    /* JADX INFO: renamed from: n */
    public static final yn3 f3245n;

    /* JADX INFO: renamed from: o */
    public static String f3246o;

    /* JADX INFO: renamed from: p */
    public static int f3247p;

    /* JADX INFO: renamed from: q */
    public static Boolean f3248q;

    static {
        int i = 29;
        f3242k = new so3(pi3.class, new sg1(i));
        f3243l = new qo3("type.googleapis.com/google.crypto.tink.AesEaxKey", new eh1(i));
        f3244m = new ao3(ni3.class, new vh1(i));
        f3245n = new yn3("type.googleapis.com/google.crypto.tink.AesEaxKey", new di1(i));
    }

    /* JADX INFO: renamed from: A */
    public static String m2442A(String str) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public static za3 m2443B(pi3 pi3Var) throws GeneralSecurityException {
        pg3 pg3VarM2448G = m2448G(pi3Var.f10351c);
        yq3 yq3VarM9230v = zq3.m9230v();
        ar3 ar3VarM1159v = br3.m1159v();
        int i = pi3Var.f10350b;
        ar3VarM1159v.m5854c();
        ((br3) ar3VarM1159v.f8956b).zzd = i;
        br3 br3Var = (br3) ar3VarM1159v.m5853b();
        yq3VarM9230v.m5854c();
        zq3.m9233z((zq3) yq3VarM9230v.f8956b, br3Var);
        int i2 = pi3Var.f10349a;
        yq3VarM9230v.m5854c();
        ((zq3) yq3VarM9230v.f8956b).zzf = i2;
        return za3.m9098b("type.googleapis.com/google.crypto.tink.AesEaxKey", ((zq3) yq3VarM9230v.m5853b()).m1022d(), pg3VarM2448G);
    }

    /* JADX INFO: renamed from: C */
    public static final ek3 m2444C(gk3 gk3Var) throws zj3 {
        try {
            fk3 fk3VarM3412x = gk3Var.m3412x();
            if (fk3VarM3412x == null) {
                throw new zj3("Parser being asked to parse an empty input stream");
            }
            try {
                byte b = fk3VarM3412x.f4019b;
                byte b2 = fk3VarM3412x.f4018a;
                int i = 0;
                if (b2 == -128) {
                    long jM3409f = gk3Var.m3409f();
                    if (jM3409f > 1000) {
                        throw new zj3("Parser being asked to read a large CBOR array");
                    }
                    m2446E(b, jM3409f);
                    ek3[] ek3VarArr = new ek3[(int) jM3409f];
                    while (i < jM3409f) {
                        ek3VarArr[i] = m2444C(gk3Var);
                        i++;
                    }
                    return new wj3(lg3.m5041A(ek3VarArr));
                }
                try {
                    if (b2 != -96) {
                        if (b2 == -64) {
                            throw new zj3("Tags are currently unsupported");
                        }
                        if (b2 == -32) {
                            return new xj3(gk3Var.m3413y());
                        }
                        if (b2 == 0 || b2 == 32) {
                            long jM3410g = gk3Var.m3410g();
                            m2446E(b, jM3410g > 0 ? jM3410g : ~jM3410g);
                            return new ak3(jM3410g);
                        }
                        if (b2 == 64) {
                            gk3Var.m3406B((byte) 64);
                            byte[] bArrM3408D = gk3Var.m3408D();
                            int length = bArrM3408D.length;
                            m2446E(b, length);
                            return new yj3(pj3.m6498w(bArrM3408D, length));
                        }
                        if (b2 != 96) {
                            throw new zj3("Unidentifiable major type: " + ((b2 >> 5) & 7));
                        }
                        gk3Var.m3406B((byte) 96);
                        String str = new String(gk3Var.m3408D(), StandardCharsets.UTF_8);
                        m2446E(b, str.length());
                        return new ck3(str);
                    }
                    long jM3411w = gk3Var.m3411w();
                    if (jM3411w > 1000) {
                        throw new zj3("Parser being asked to read a large CBOR map");
                    }
                    m2446E(b, jM3411w);
                    int i2 = (int) jM3411w;
                    sy2[] sy2VarArr = new sy2[i2];
                    ek3 ek3Var = null;
                    int i3 = 0;
                    while (i3 < jM3411w) {
                        ek3 ek3VarM2444C = m2444C(gk3Var);
                        if (ek3Var != null && ek3VarM2444C.compareTo(ek3Var) <= 0) {
                            throw new C0323es("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + ek3Var.toString() + "\nCurrent key: " + ek3VarM2444C.toString());
                        }
                        sy2VarArr[i3] = new sy2(22, ek3VarM2444C, m2444C(gk3Var));
                        i3++;
                        ek3Var = ek3VarM2444C;
                    }
                    TreeMap treeMap = new TreeMap();
                    while (i < i2) {
                        sy2 sy2Var = sy2VarArr[i];
                        if (treeMap.containsKey((ek3) sy2Var.f12164b)) {
                            throw new C0323es("Attempted to add duplicate key to canonical CBOR Map.");
                        }
                        treeMap.put((ek3) sy2Var.f12164b, (ek3) sy2Var.f12165c);
                        i++;
                    }
                    return new bk3(yg3.m8856c(treeMap));
                } catch (RuntimeException e) {
                    e = e;
                    throw new zj3(e);
                }
            } catch (IOException | RuntimeException e2) {
                e = e2;
            }
        } catch (IOException e3) {
            throw new zj3(e3);
        }
    }

    /* JADX INFO: renamed from: D */
    public static ni3 m2445D(ry0 ry0Var) throws GeneralSecurityException {
        if (!((String) ry0Var.f11742b).equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            pt1.m6581o("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
            return null;
        }
        try {
            hd3 hd3Var = (hd3) ry0Var.f11743c;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            xq3 xq3VarM8633w = xq3.m8633w(hd3Var, md3.f7734a);
            if (xq3VarM8633w.m8635u() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            ya3 ya3Var = new ya3(6);
            ya3Var.m8781d(xq3VarM8633w.m8637y().mo2674q());
            ya3Var.m8779b(xq3VarM8633w.m8636x().m1162u());
            ya3Var.m8782e();
            ya3Var.f14819e = m2449H((pg3) ry0Var.f11745e);
            pi3 pi3VarM8785h = ya3Var.m8785h();
            za3 za3Var = new za3(7, false);
            za3Var.f15362b = pi3VarM8785h;
            za3Var.f15363c = new z42(sa3.m7230a(xq3VarM8633w.m8637y().m3687B()));
            za3Var.f15364d = (Integer) ry0Var.f11746f;
            return za3Var.m9102e();
        } catch (vd3 unused) {
            xv2.m8669l("Parsing AesEaxKey failed");
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public static final void m2446E(byte b, long j) throws C0323es {
        switch (b) {
            case 24:
                if (j < 24) {
                    xv2.m8664g(" after add info could have been represented in 0 additional bytes, but used 1", j);
                    break;
                }
                break;
            case 25:
                if (j < 256) {
                    xv2.m8664g(" after add info could have been represented in 0-1 additional bytes, but used 2", j);
                    break;
                }
                break;
            case 26:
                if (j < 65536) {
                    xv2.m8664g(" after add info could have been represented in 0-2 additional bytes, but used 4", j);
                    break;
                }
                break;
            case 27:
                if (j < 4294967296L) {
                    xv2.m8664g(" after add info could have been represented in 0-4 additional bytes, but used 8", j);
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: F */
    public static pi3 m2447F(za3 za3Var) throws GeneralSecurityException {
        String str = (String) za3Var.f15363c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            pt1.m6581o("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ".concat(String.valueOf(str)));
            return null;
        }
        try {
            hd3 hd3Var = (hd3) za3Var.f15362b;
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            zq3 zq3VarM9231w = zq3.m9231w(hd3Var, md3.f7734a);
            ya3 ya3Var = new ya3(6);
            ya3Var.m8781d(zq3VarM9231w.m9234u());
            ya3Var.m8779b(zq3VarM9231w.m9235x().m1162u());
            ya3Var.m8782e();
            ya3Var.f14819e = m2449H((pg3) za3Var.f15364d);
            return ya3Var.m8785h();
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e);
        }
    }

    /* JADX INFO: renamed from: G */
    public static pg3 m2448G(gf3 gf3Var) throws GeneralSecurityException {
        if (gf3Var == gf3.f4476f) {
            return pg3.f10317c;
        }
        if (gf3Var == gf3.f4477m) {
            return pg3.f10320f;
        }
        if (gf3Var == gf3.f4478n) {
            return pg3.f10319e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(gf3Var)));
    }

    /* JADX INFO: renamed from: H */
    public static gf3 m2449H(pg3 pg3Var) throws GeneralSecurityException {
        if (pg3Var == pg3.f10317c) {
            return gf3.f4476f;
        }
        if (pg3Var == pg3.f10320f || pg3Var == pg3.f10318d) {
            return gf3.f4477m;
        }
        if (pg3Var == pg3.f10319e) {
            return gf3.f4478n;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
    }

    /* JADX INFO: renamed from: a */
    public static final rq1 m2450a(BackEvent backEvent) {
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        return new rq1(backEvent.getSwipeEdge(), backEvent.getProgress(), touchX, touchY, Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
    }

    /* JADX INFO: renamed from: b */
    public static void m2451b(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j32.f5960D, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m2453d(context, f3241j, "Theme.MaterialComponents");
            }
        }
        m2453d(context, f3240i, "Theme.AppCompat");
    }

    /* JADX INFO: renamed from: c */
    public static void m2452c(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j32.f5960D, i, i2);
        boolean z = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
            int length = iArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    typedArrayObtainStyledAttributes2.recycle();
                    z = true;
                    break;
                } else {
                    if (typedArrayObtainStyledAttributes2.getResourceId(iArr2[i3], -1) == -1) {
                        typedArrayObtainStyledAttributes2.recycle();
                        break;
                    }
                    i3++;
                }
            }
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z = true;
            break;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            return;
        }
        pt1.m6581o("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
    }

    /* JADX INFO: renamed from: d */
    public static void m2453d(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i = 0; i < iArr.length; i++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i)) {
                typedArrayObtainStyledAttributes.recycle();
                pt1.m6581o(hl0.m3742g("The style on this component requires your app theme to be ", str, " (or a descendant)."));
                return;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: e */
    public static tw0 m2454e(String str, String str2) {
        Exception excM8673a;
        try {
            bx0 bx0Var = new bx0(new C0405h(26), null);
            if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_ABORT_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(0), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_CONSTRAINT_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(1), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_DATA_CLONE_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(2), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_DATA_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(3), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_ENCODING_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(4), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_HIERARCHY_REQUEST_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(5), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_IN_USE_ATTRIBUTE_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(6), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_CHARACTER_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(7), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_MODIFICATION_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(8), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_NODE_TYPE_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(9), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_STATE_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(10), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NAMESPACE_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(11), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NETWORK_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(12), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NO_MODIFICATION_ALLOWED_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(13), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_ALLOWED_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(14), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_FOUND_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(15), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_READABLE_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(16), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_NOT_SUPPORTED_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(17), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_OPERATION_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(18), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_OPT_OUT_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(19), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_QUOTA_EXCEEDED_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(20), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_READ_ONLY_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(21), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_SECURITY_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(22), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_SYNTAX_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(23), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_TIMEOUT_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(24), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_TRANSACTION_INACTIVE_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(25), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_UNKNOWN_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(26), str2, bx0Var);
            } else if (str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_VERSION_ERROR")) {
                excM8673a = xx0.m8673a(new C0405h(27), str2, bx0Var);
            } else {
                if (!str.equals("androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_WRONG_DOCUMENT_ERROR")) {
                    throw new pt0();
                }
                excM8673a = xx0.m8673a(new C0405h(28), str2, bx0Var);
            }
            return (tw0) excM8673a;
        } catch (pt0 unused) {
            return new sw0(str2, str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m2455f(View view, k03 k03Var) {
        int paddingStart = view.getPaddingStart();
        int paddingTop = view.getPaddingTop();
        int paddingEnd = view.getPaddingEnd();
        int paddingBottom = view.getPaddingBottom();
        jv1 jv1Var = new jv1();
        jv1Var.f6417a = paddingStart;
        jv1Var.f6418b = paddingTop;
        jv1Var.f6419c = paddingEnd;
        jv1Var.f6420d = paddingBottom;
        sy2 sy2Var = new sy2(2, k03Var, jv1Var);
        WeakHashMap weakHashMap = fz2.f4305a;
        xy2.m8701c(view, sy2Var);
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new j03());
        }
    }

    /* JADX INFO: renamed from: g */
    public static final Object m2456g(ee2 ee2Var, long j, ju0 ju0Var) {
        while (true) {
            if (ee2Var.f3473e >= j && !ee2Var.mo2688g()) {
                return ee2Var;
            }
            Object objM6346e = ee2Var.m6346e();
            ji3 ji3Var = f3232a;
            if (objM6346e == ji3Var) {
                return ji3Var;
            }
            ee2 ee2Var2 = (ee2) ((AbstractC0702ov) objM6346e);
            if (ee2Var2 == null) {
                ee2Var2 = (ee2) ju0Var.invoke(Long.valueOf(ee2Var.f3473e + 1), ee2Var);
                if (ee2Var.m6350j(ee2Var2)) {
                    if (ee2Var.mo2688g()) {
                        ee2Var.m6349i();
                    }
                }
            }
            ee2Var = ee2Var2;
        }
    }

    /* JADX INFO: renamed from: h */
    public static HashMap m2457h(InterfaceC0773qr interfaceC0773qr) {
        HashMap map = new HashMap();
        map.put("timestamp", Long.valueOf(interfaceC0773qr.millis()));
        return map;
    }

    /* JADX INFO: renamed from: i */
    public static final Class m2458i(C0845sp c0845sp) {
        Class clsMo7072a = c0845sp.mo7072a();
        clsMo7072a.getClass();
        return clsMo7072a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: j */
    public static final Class m2459j(C0845sp c0845sp) {
        c0845sp.getClass();
        Class clsMo7072a = c0845sp.mo7072a();
        if (clsMo7072a.isPrimitive()) {
            String name = clsMo7072a.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsMo7072a;
    }

    /* JADX INFO: renamed from: k */
    public static String m2460k() throws Throwable {
        BufferedReader bufferedReader;
        if (f3246o == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f3246o = Application.getProcessName();
            } else {
                int iMyPid = f3247p;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f3247p = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                strTrim = null;
                try {
                    if (iMyPid > 0) {
                        try {
                            StringBuilder sb = new StringBuilder(String.valueOf(iMyPid).length() + 14);
                            sb.append("/proc/");
                            sb.append(iMyPid);
                            sb.append("/cmdline");
                            String string = sb.toString();
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                bufferedReader = new BufferedReader(new FileReader(string));
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                try {
                                    String line = bufferedReader.readLine();
                                    do0.m2306i(line);
                                    strTrim = line.trim();
                                    bufferedReader.close();
                                } catch (IOException unused) {
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    f3246o = strTrim;
                                    return f3246o;
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedReader2 = bufferedReader;
                                    if (bufferedReader2 != null) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                throw th2;
                            }
                        } catch (IOException unused3) {
                            bufferedReader = null;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (IOException unused4) {
                }
                f3246o = strTrim;
            }
        }
        return f3246o;
    }

    /* JADX INFO: renamed from: l */
    public static final C0464im m2461l(InterfaceC0659nx interfaceC0659nx) {
        if (!(interfaceC0659nx instanceof fa0)) {
            return new C0464im(1, interfaceC0659nx);
        }
        C0464im c0464imM3015k = ((fa0) interfaceC0659nx).m3015k();
        if (c0464imM3015k != null) {
            if (!c0464imM3015k.m4157A()) {
                c0464imM3015k = null;
            }
            if (c0464imM3015k != null) {
                return c0464imM3015k;
            }
        }
        return new C0464im(2, interfaceC0659nx);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX INFO: renamed from: m */
    public static byte[] m2462m(Context context, String str) throws PackageManager.NameNotFoundException {
        MessageDigest messageDigest;
        PackageInfo packageInfo = w33.m8130a(context).f8298b.getPackageManager().getPackageInfo(str, 64);
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null && signatureArr.length == 1) {
            for (int i = 0; i < 2; i++) {
                try {
                    messageDigest = MessageDigest.getInstance("SHA1");
                    if (messageDigest != null) {
                        if (messageDigest != null) {
                            return messageDigest.digest(packageInfo.signatures[0].toByteArray());
                        }
                    }
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            messageDigest = null;
            if (messageDigest != null) {
                return messageDigest.digest(packageInfo.signatures[0].toByteArray());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static final void m2463n(InterfaceC1113zx interfaceC1113zx, Throwable th) {
        if (th instanceof ea0) {
            th = ((ea0) th).f3397a;
        }
        try {
            C0631n5 c0631n5 = (C0631n5) interfaceC1113zx.get(ae0.f201b);
            if (c0631n5 != null) {
                c0631n5.m5544w(th);
            } else {
                cy0.m2093x(interfaceC1113zx, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                r43.m6894b(runtimeException, th);
                th = runtimeException;
            }
            cy0.m2093x(interfaceC1113zx, th);
        }
    }

    /* JADX INFO: renamed from: o */
    public static TypedArray m2464o(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m2451b(context, attributeSet, i, i2);
        m2452c(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    /* JADX INFO: renamed from: p */
    public static s31 m2465p(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m2451b(context, attributeSet, i, i2);
        m2452c(context, attributeSet, iArr, i, i2, iArr2);
        return new s31(21, context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* JADX INFO: renamed from: s */
    public static PorterDuff.Mode m2466s(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    /* JADX INFO: renamed from: t */
    public static Object m2467t(Object obj, xx0 xx0Var, HashMap map) {
        if (!(obj instanceof Map)) {
            return obj;
        }
        Map map2 = (Map) obj;
        if (map2.containsKey(".sv")) {
            Object obj2 = map2.get(".sv");
            Object objValueOf = null;
            objValueOf = null;
            objValueOf = null;
            objValueOf = null;
            objValueOf = null;
            if (obj2 instanceof String) {
                String str = (String) obj2;
                if ("timestamp".equals(str) && map.containsKey(str)) {
                    objValueOf = map.get(str);
                }
            } else if (obj2 instanceof Map) {
                Map map3 = (Map) obj2;
                if (map3.containsKey("increment")) {
                    Object obj3 = map3.get("increment");
                    if (obj3 instanceof Number) {
                        Number number = (Number) obj3;
                        rr1 rr1VarMo5201m = xx0Var.mo5201m();
                        objValueOf = number;
                        if (rr1VarMo5201m.mo1773j()) {
                            objValueOf = number;
                            if (rr1VarMo5201m.getValue() instanceof Number) {
                                Number number2 = (Number) rr1VarMo5201m.getValue();
                                if ((number instanceof Double) || (number instanceof Float) || (number2 instanceof Double) || (number2 instanceof Float)) {
                                    objValueOf = Double.valueOf(number2.doubleValue() + number.doubleValue());
                                } else {
                                    long jLongValue = number.longValue();
                                    long jLongValue2 = number2.longValue();
                                    long j = jLongValue + jLongValue2;
                                    if (((jLongValue ^ j) & (jLongValue2 ^ j)) >= 0) {
                                        objValueOf = Long.valueOf(j);
                                    } else {
                                        objValueOf = Double.valueOf(number2.doubleValue() + number.doubleValue());
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (objValueOf != null) {
                return objValueOf;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: u */
    public static C0363fv m2468u(C0363fv c0363fv, do2 do2Var, iw1 iw1Var, HashMap map) {
        C0363fv c0363fvM3160a = C0363fv.f4219b;
        for (Map.Entry entry : c0363fv.f4220a) {
            c0363fvM3160a = c0363fvM3160a.m3160a((iw1) entry.getKey(), m2469v((rr1) entry.getValue(), new lx2(do2Var, iw1Var.m4222q((iw1) entry.getKey())), map));
        }
        return c0363fvM3160a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        if (r4 == false) goto L13;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static rr1 m2469v(rr1 rr1Var, xx0 xx0Var, HashMap map) {
        Object value = rr1Var.mo1769f().getValue();
        Object objM2467t = m2467t(value, xx0Var.mo5200f(C1067yo.m8899c(".priority")), map);
        boolean zEquals = false;
        if (rr1Var.mo1773j()) {
            Object objM2467t2 = m2467t(rr1Var.getValue(), xx0Var, map);
            if (objM2467t2.equals(rr1Var.getValue())) {
                if (objM2467t == value) {
                    zEquals = true;
                } else if (objM2467t != null && value != null) {
                    zEquals = objM2467t.equals(value);
                }
            }
            return k61.m4667a(objM2467t2, cy0.m2062C(null, objM2467t));
        }
        if (!rr1Var.isEmpty()) {
            C0247cp c0247cp = (C0247cp) rr1Var;
            s82 s82Var = new s82();
            s82Var.f11874a = c0247cp;
            c0247cp.m1767d(new df2(xx0Var, map, s82Var), false);
            boolean zEquals2 = ((rr1) s82Var.f11874a).mo1769f().equals(objM2467t);
            rr1 rr1Var2 = (rr1) s82Var.f11874a;
            return !zEquals2 ? rr1Var2.mo1770g(cy0.m2062C(null, objM2467t)) : rr1Var2;
        }
        return rr1Var;
    }

    /* JADX INFO: renamed from: w */
    public static final Intent m2470w() {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("mailto:"));
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"gameraadilmods@gmail.com"});
        intent.putExtra("android.intent.extra.SUBJECT", "Request App removal - Aadil Virtual");
        intent.putExtra("android.intent.extra.TEXT", "Game name:\nPackage name:\nDeveloper / company name:\nOfficial website:\n\nI request the removal of this app from Aadil Virtual.");
        intent.addFlags(268435456);
        return intent;
    }

    /* JADX INFO: renamed from: x */
    public static void m2471x(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0595m6.m5253u(view, charSequence);
            return;
        }
        tr2 tr2Var = tr2.f12503q;
        if (tr2Var != null && tr2Var.f12505a == view) {
            tr2.m7586b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new tr2(view, charSequence);
            return;
        }
        tr2 tr2Var2 = tr2.f12504r;
        if (tr2Var2 != null && tr2Var2.f12505a == view) {
            tr2Var2.m7587a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* JADX INFO: renamed from: y */
    public static final Object m2472y(Object obj) {
        y41 y41Var;
        z41 z41Var = obj instanceof z41 ? (z41) obj : null;
        return (z41Var == null || (y41Var = z41Var.f15248a) == null) ? obj : y41Var;
    }

    /* JADX INFO: renamed from: z */
    public static ry0 m2473z(ni3 ni3Var) {
        wq3 wq3VarM8632v = xq3.m8632v();
        pi3 pi3Var = ni3Var.f8489i;
        ar3 ar3VarM1159v = br3.m1159v();
        int i = pi3Var.f10350b;
        ar3VarM1159v.m5854c();
        ((br3) ar3VarM1159v.f8956b).zzd = i;
        br3 br3Var = (br3) ar3VarM1159v.m5853b();
        wq3VarM8632v.m5854c();
        xq3.m8631A((xq3) wq3VarM8632v.f8956b, br3Var);
        byte[] bArrM7231b = ((sa3) ni3Var.f8490j.f15249a).m7231b();
        gd3 gd3VarM3685y = hd3.m3685y(bArrM7231b, 0, bArrM7231b.length);
        wq3VarM8632v.m5854c();
        xq3.m8634z((xq3) wq3VarM8632v.f8956b, gd3VarM3685y);
        return ry0.m7144j("type.googleapis.com/google.crypto.tink.AesEaxKey", ((xq3) wq3VarM8632v.m5853b()).m1022d(), mg3.f7773d, m2448G(ni3Var.f8489i.f10351c), ni3Var.f8492l);
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo2474q(Throwable th);

    /* JADX INFO: renamed from: r */
    public abstract void mo2475r(if2 if2Var);
}
