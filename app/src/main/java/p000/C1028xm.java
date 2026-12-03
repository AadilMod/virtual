package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: xm */
/* JADX INFO: loaded from: classes.dex */
public final class C1028xm implements ys2 {

    /* JADX INFO: renamed from: a */
    public final w73 f14496a;

    /* JADX INFO: renamed from: b */
    public final ConnectivityManager f14497b;

    /* JADX INFO: renamed from: c */
    public final Context f14498c;

    /* JADX INFO: renamed from: d */
    public final URL f14499d;

    /* JADX INFO: renamed from: e */
    public final vh1 f14500e;

    /* JADX INFO: renamed from: f */
    public final vh1 f14501f;

    /* JADX INFO: renamed from: g */
    public final int f14502g;

    public C1028xm(Context context, vh1 vh1Var, vh1 vh1Var2) {
        v91 v91Var = new v91();
        C0832sc c0832sc = C0832sc.f11896a;
        v91Var.m7952a(AbstractC0725ph.class, c0832sc);
        v91Var.m7952a(C0833sd.class, c0832sc);
        C1092zc c1092zc = C1092zc.f15372a;
        v91Var.m7952a(qf1.class, c1092zc);
        v91Var.m7952a(C0722pe.class, c1092zc);
        C0870tc c0870tc = C0870tc.f12328a;
        v91Var.m7952a(AbstractC0249cr.class, c0870tc);
        v91Var.m7952a(C0871td.class, c0870tc);
        C0795rc c0795rc = C0795rc.f11434a;
        v91Var.m7952a(AbstractC0448i5.class, c0795rc);
        v91Var.m7952a(C0759qd.class, c0795rc);
        C1055yc c1055yc = C1055yc.f14834a;
        v91Var.m7952a(mf1.class, c1055yc);
        v91Var.m7952a(C0677oe.class, c1055yc);
        C0907uc c0907uc = C0907uc.f12733a;
        v91Var.m7952a(AbstractC1035xt.class, c0907uc);
        v91Var.m7952a(C0908ud.class, c0907uc);
        C1018xc c1018xc = C1018xc.f14321a;
        v91Var.m7952a(vi0.class, c1018xc);
        v91Var.m7952a(C0103ce.class, c1018xc);
        C0981wc c0981wc = C0981wc.f13816a;
        v91Var.m7952a(ui0.class, c0981wc);
        v91Var.m7952a(C0067be.class, c0981wc);
        C0014ad c0014ad = C0014ad.f180a;
        v91Var.m7952a(gr1.class, c0014ad);
        v91Var.m7952a(C0797re.class, c0014ad);
        C0944vc c0944vc = C0944vc.f13274a;
        v91Var.m7952a(fi0.class, c0944vc);
        v91Var.m7952a(C0015ae.class, c0944vc);
        v91Var.f13216d = true;
        this.f14496a = new w73(v91Var);
        this.f14498c = context;
        this.f14497b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f14499d = m8615b(C0280dl.f3029c);
        this.f14500e = vh1Var2;
        this.f14501f = vh1Var;
        this.f14502g = 130000;
    }

    /* JADX INFO: renamed from: b */
    public static URL m8615b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(li2.m5067h("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:34:0x010d  */
    /* JADX INFO: renamed from: a */
    public final C1056yd m8616a(C1056yd c1056yd) {
        int type;
        int subtype;
        HashMap map;
        String simOperator;
        NetworkInfo activeNetworkInfo = this.f14497b.getActiveNetworkInfo();
        C1019xd c1019xdM8810c = c1056yd.m8810c();
        int i = Build.VERSION.SDK_INT;
        HashMap map2 = (HashMap) c1019xdM8810c.f14348a;
        if (map2 == null) {
            C0933v1.m7860g("Property \"autoMetadata\" has not been set");
            return null;
        }
        map2.put("sdk-version", String.valueOf(i));
        c1019xdM8810c.m8531a("model", Build.MODEL);
        c1019xdM8810c.m8531a("hardware", Build.HARDWARE);
        c1019xdM8810c.m8531a("device", Build.DEVICE);
        c1019xdM8810c.m8531a("product", Build.PRODUCT);
        c1019xdM8810c.m8531a("os-uild", Build.ID);
        c1019xdM8810c.m8531a("manufacturer", Build.MANUFACTURER);
        c1019xdM8810c.m8531a("fingerprint", Build.FINGERPRINT);
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map3 = (HashMap) c1019xdM8810c.f14348a;
        if (map3 == null) {
            C0933v1.m7860g("Property \"autoMetadata\" has not been set");
            return null;
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = fr1.f4182a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map4 = (HashMap) c1019xdM8810c.f14348a;
        if (map4 == null) {
            C0933v1.m7860g("Property \"autoMetadata\" has not been set");
            return null;
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = er1.f3636a;
                subtype = 100;
            } else if (((er1) er1.f3636a.get(subtype)) == null) {
            }
            map = (HashMap) c1019xdM8810c.f14348a;
            if (map != null) {
                C0933v1.m7860g("Property \"autoMetadata\" has not been set");
                return null;
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            c1019xdM8810c.m8531a("country", Locale.getDefault().getCountry());
            c1019xdM8810c.m8531a("locale", Locale.getDefault().getLanguage());
            Context context = this.f14498c;
            simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            if (simOperator == null) {
                simOperator = "";
            }
            c1019xdM8810c.m8531a("mcc_mnc", simOperator);
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                ay0.m753k(e, "CctTransportBackend", "Unable to find version code for package");
            }
            c1019xdM8810c.m8531a("application_build", Integer.toString(i2));
            return c1019xdM8810c.m8533c();
        }
        SparseArray sparseArray3 = er1.f3636a;
        subtype = 0;
        map = (HashMap) c1019xdM8810c.f14348a;
        if (map != null) {
            C0933v1.m7860g("Property \"autoMetadata\" has not been set");
            return null;
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        c1019xdM8810c.m8531a("country", Locale.getDefault().getCountry());
        c1019xdM8810c.m8531a("locale", Locale.getDefault().getLanguage());
        Context context2 = this.f14498c;
        simOperator = ((TelephonyManager) context2.getSystemService("phone")).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        c1019xdM8810c.m8531a("mcc_mnc", simOperator);
        i2 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        c1019xdM8810c.m8531a("application_build", Integer.toString(i2));
        return c1019xdM8810c.m8533c();
    }
}
