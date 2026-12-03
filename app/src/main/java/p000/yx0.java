package p000;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class yx0 {

    /* JADX INFO: renamed from: c */
    public static final vh1 f15145c;

    /* JADX INFO: renamed from: d */
    public static final di1 f15146d;

    /* JADX INFO: renamed from: j */
    public static volatile boolean f15152j = true;

    /* JADX INFO: renamed from: a */
    public static final ji3 f15143a = new ji3("RESUME_TOKEN", 5);

    /* JADX INFO: renamed from: b */
    public static final i12 f15144b = new i12(new qm0(14));

    /* JADX INFO: renamed from: e */
    public static final sg1 f15147e = new sg1(9);

    /* JADX INFO: renamed from: f */
    public static final so3 f15148f = new so3(qj3.class, new eh1(25));

    /* JADX INFO: renamed from: g */
    public static final qo3 f15149g = new qo3("type.googleapis.com/google.crypto.tink.KmsAeadKey", new vh1(25));

    /* JADX INFO: renamed from: h */
    public static final ao3 f15150h = new ao3(oj3.class, new di1(25));

    /* JADX INFO: renamed from: i */
    public static final yn3 f15151i = new yn3("type.googleapis.com/google.crypto.tink.KmsAeadKey", new sg1(26));

    static {
        int i = 8;
        f15145c = new vh1(i);
        f15146d = new di1(i);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8960a(BitmapFactory.Options options) {
        if (Build.VERSION.SDK_INT == 34 && options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return ((Boolean) f15144b.get()).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static void m8961b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        C0933v1.m7865l(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m8962c(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i <= i2) {
                return;
            }
            pt1.m6581o(li2.m5065f("fromIndex: ", i, i2, " > toIndex: "));
        } else {
            throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m8963d(n52 n52Var, ge0 ge0Var, View view, View view2, b52 b52Var, boolean z) {
        if (b52Var.m960v() == 0 || n52Var.m5546b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(b52.m930H(view) - b52.m930H(view2)) + 1;
        }
        return Math.min(ge0Var.mo1219l(), ge0Var.mo1209b(view2) - ge0Var.mo1212e(view));
    }

    /* JADX INFO: renamed from: e */
    public static int m8964e(n52 n52Var, ge0 ge0Var, View view, View view2, b52 b52Var, boolean z, boolean z2) {
        if (b52Var.m960v() == 0 || n52Var.m5546b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (n52Var.m5546b() - Math.max(b52.m930H(view), b52.m930H(view2))) - 1) : Math.max(0, Math.min(b52.m930H(view), b52.m930H(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(ge0Var.mo1209b(view2) - ge0Var.mo1212e(view)) / (Math.abs(b52.m930H(view) - b52.m930H(view2)) + 1))) + (ge0Var.mo1218k() - ge0Var.mo1212e(view)));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: f */
    public static int m8965f(n52 n52Var, ge0 ge0Var, View view, View view2, b52 b52Var, boolean z) {
        if (b52Var.m960v() == 0 || n52Var.m5546b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return n52Var.m5546b();
        }
        return (int) (((ge0Var.mo1209b(view2) - ge0Var.mo1212e(view)) / (Math.abs(b52.m930H(view) - b52.m930H(view2)) + 1)) * n52Var.m5546b());
    }

    /* JADX INFO: renamed from: g */
    public static final jc2 m8966g(jp1 jp1Var) {
        LinkedHashMap linkedHashMap = jp1Var.f3a;
        rc2 rc2Var = (rc2) linkedHashMap.get(f15145c);
        Bundle bundle = null;
        if (rc2Var == null) {
            pt1.m6581o("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        tz2 tz2Var = (tz2) linkedHashMap.get(f15146d);
        if (tz2Var == null) {
            pt1.m6581o("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) linkedHashMap.get(f15147e);
        String str = (String) linkedHashMap.get(my0.f8102d);
        if (str == null) {
            pt1.m6581o("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        pc2 pc2VarM2850w = rc2Var.mo3846b().m2850w();
        mc2 mc2Var = pc2VarM2850w instanceof mc2 ? (mc2) pc2VarM2850w : null;
        if (mc2Var == null) {
            C0933v1.m7860g("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap2 = m8970k(tz2Var).f8365b;
        jc2 jc2Var = (jc2) linkedHashMap2.get(str);
        if (jc2Var != null) {
            return jc2Var;
        }
        mc2Var.m5324b();
        Bundle bundle3 = mc2Var.f7723c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = zx0.m9288a((wv1[]) Arrays.copyOf(new wv1[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                mc2Var.f7723c = null;
            }
            bundle = bundle4;
        }
        jc2 jc2VarM8395s = wx0.m8395s(bundle, bundle2);
        linkedHashMap2.put(str, jc2VarM8395s);
        return jc2VarM8395s;
    }

    /* JADX INFO: renamed from: h */
    public static final void m8967h(rc2 rc2Var) {
        wb1 wb1Var = rc2Var.mo3682i().f6123c;
        if (wb1Var != wb1.f13809b && wb1Var != wb1.f13810c) {
            pt1.m6581o("Failed requirement.");
        } else if (rc2Var.mo3846b().m2850w() == null) {
            mc2 mc2Var = new mc2(rc2Var.mo3846b(), (tz2) rc2Var);
            rc2Var.mo3846b().m2825I("androidx.lifecycle.internal.SavedStateHandlesProvider", mc2Var);
            rc2Var.mo3682i().m4445a(new o42(mc2Var, 4));
        }
    }

    /* JADX INFO: renamed from: i */
    public static Drawable m8968i(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f15152j) {
                return m8971l(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return context2.getDrawable(i);
        } catch (NoClassDefFoundError unused2) {
            f15152j = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = z82.f15309a;
        return resources.getDrawable(i, theme);
    }

    /* JADX INFO: renamed from: j */
    public static Object m8969j(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC0371g2.m3253c(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final nc2 m8970k(tz2 tz2Var) {
        lc2 lc2Var = new lc2();
        a00 a00VarMo3847f = tz2Var instanceof m11 ? ((m11) tz2Var).mo3847f() : C1115zz.f15783b;
        a00VarMo3847f.getClass();
        sz2 sz2VarMo3848g = tz2Var.mo3848g();
        sz2VarMo3848g.getClass();
        return (nc2) new if2(sz2VarMo3848g, lc2Var, a00VarMo3847f).m4043S(y52.m8739a(nc2.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    /* JADX INFO: renamed from: l */
    public static Drawable m8971l(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            C0622mx c0622mx = new C0622mx(context);
            c0622mx.f8082b = theme;
            c0622mx.m5476a(theme.getResources().getConfiguration());
            context = c0622mx;
        }
        return xk1.m8590h(context, i);
    }

    /* JADX INFO: renamed from: m */
    public static void m8972m() {
        Log.isLoggable("FIAM.Display", 3);
    }

    /* JADX INFO: renamed from: n */
    public static void m8973n(String str) {
        Log.e("FIAM.Display", str);
    }

    /* JADX INFO: renamed from: o */
    public static lr0 m8974o(XmlResourceParser xmlResourceParser, Resources resources) throws Throwable {
        int next;
        int i;
        TypedArray typedArray;
        do {
            next = xmlResourceParser.next();
            i = 2;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            m8978s(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), e32.f3320b);
        int i2 = 0;
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(5);
        String string3 = typedArrayObtainAttributes.getString(6);
        String string4 = typedArrayObtainAttributes.getString(2);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int i3 = 3;
        int integer = typedArrayObtainAttributes.getInteger(3, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(4, 500);
        String string5 = typedArrayObtainAttributes.getString(7);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), e32.f3321c);
                        int i4 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i5 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i6 = typedArrayObtainAttributes2.getInt(i5, 0);
                        int i7 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i7, 0);
                        String string7 = typedArrayObtainAttributes2.getString(i7);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            m8978s(xmlResourceParser);
                        }
                        arrayList.add(new nr0(i4, i6, resourceId2, string7, string6, z));
                    } else {
                        m8978s(xmlResourceParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new mr0((nr0[]) arrayList.toArray(new nr0[0]));
        }
        List listM8975p = m8975p(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlResourceParser.next() != i3) {
            if (xmlResourceParser.getEventType() == i) {
                if (xmlResourceParser.getName().equals("fallback")) {
                    TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), e32.f3322d);
                    try {
                        String string8 = typedArrayObtainAttributes3.getString(i2);
                        String string9 = typedArrayObtainAttributes3.getString(1);
                        String string10 = typedArrayObtainAttributes3.getString(i);
                        if (string8 == null) {
                            typedArray = typedArrayObtainAttributes3;
                            throw new XmlPullParserException("query attribute must be set in fallback element");
                        }
                        while (xmlResourceParser.next() != i3) {
                            m8978s(xmlResourceParser);
                        }
                        try {
                            typedArray = typedArrayObtainAttributes3;
                            try {
                                er0 er0Var = new er0(string, string2, string8, listM8975p, string9, string10);
                                typedArray.recycle();
                                arrayList2.add(er0Var);
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            typedArray = typedArrayObtainAttributes3;
                        }
                        th = th;
                    } catch (Throwable th3) {
                        th = th3;
                        typedArray = typedArrayObtainAttributes3;
                    }
                    typedArray.recycle();
                    throw th;
                }
                m8978s(xmlResourceParser);
                i3 = i3;
                integer = integer;
                i = 2;
                i2 = 0;
            }
        }
        int i8 = integer;
        if (!arrayList2.isEmpty()) {
            return new or0(arrayList2, i8, integer2, string5);
        }
        if (string3 == null) {
            pt1.m6581o("The provider font XML requires query attribute or fallback children.");
            return null;
        }
        arrayList2.add(new er0(string, string2, string3, listM8975p, null, null));
        if (string4 != null) {
            arrayList2.add(new er0(string, string2, string4, listM8975p, null, null));
        }
        return new or0(arrayList2, i8, integer2, string5);
    }

    /* JADX INFO: renamed from: p */
    public static List m8975p(Resources resources, int i) {
        if (i == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: q */
    public static int m8976q(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    /* JADX INFO: renamed from: r */
    public static void m8977r(MaterialButton materialButton) {
        materialButton.setAutoSizeTextTypeUniformWithConfiguration(11, 14, 1, 2);
    }

    /* JADX INFO: renamed from: s */
    public static void m8978s(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: t */
    public static final tw0 m8979t(CharSequence charSequence, String str) {
        switch (str.hashCode()) {
            case -781118336:
                if (str.equals("android.credentials.GetCredentialException.TYPE_UNKNOWN")) {
                    return new uw0(charSequence, 2);
                }
                break;
            case -408155724:
                if (str.equals("androidx.credentials.TYPE_GET_CREDENTIAL_UNSUPPORTED_EXCEPTION")) {
                    return new zw0(charSequence);
                }
                break;
            case -45448328:
                if (str.equals("android.credentials.GetCredentialException.TYPE_INTERRUPTED")) {
                    return new uw0(charSequence, 0);
                }
                break;
            case 580557411:
                if (str.equals("android.credentials.GetCredentialException.TYPE_USER_CANCELED")) {
                    return new qw0(charSequence);
                }
                break;
            case 627896683:
                if (str.equals("android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL")) {
                    return new mr1(charSequence);
                }
                break;
            case 1594095913:
                if (str.equals("androidx.credentials.TYPE_GET_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION")) {
                    return new uw0(charSequence, 1);
                }
                break;
        }
        if (!il2.m4153G(str, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false)) {
            return new sw0(charSequence, str);
        }
        int i = bx0.f1475e;
        String string = charSequence != null ? charSequence.toString() : null;
        try {
            if (!il2.m4153G(str, "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION", false)) {
                throw new pt0();
            }
            int i2 = bx0.f1475e;
            return dy0.m2454e(str, string);
        } catch (pt0 unused) {
            return new sw0(string, str);
        }
    }

    /* JADX INFO: renamed from: u */
    public static y90 m8980u(Object obj) {
        return new y90(obj.getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: v */
    public static void m8981v(Object obj, String str, boolean z) {
        if (!z) {
            throw new C0961vt(lt2.m5146B(str, obj), 10);
        }
    }

    /* JADX INFO: renamed from: w */
    public static int m8982w(qg3 qg3Var) {
        Iterator it = qg3Var.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: x */
    public static void m8983x(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 9);
                sb.append("at index ");
                sb.append(i2);
                throw new NullPointerException(sb.toString());
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public static pg3 m8984y(gf3 gf3Var) throws GeneralSecurityException {
        if (gf3Var == gf3.f4479o) {
            return pg3.f10317c;
        }
        if (gf3Var == gf3.f4480p) {
            return pg3.f10319e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(gf3Var.f4485b));
    }
}
