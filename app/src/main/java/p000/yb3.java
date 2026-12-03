package p000;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.auth.FirebaseAuth;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class yb3 extends AsyncTask {

    /* JADX INFO: renamed from: g */
    public static final e31 f14827g = new e31("FirebaseAuth", new String[]{"GetAuthDomainTask"});

    /* JADX INFO: renamed from: a */
    public final String f14828a;

    /* JADX INFO: renamed from: b */
    public final String f14829b;

    /* JADX INFO: renamed from: c */
    public final WeakReference f14830c;

    /* JADX INFO: renamed from: d */
    public final Uri.Builder f14831d;

    /* JADX INFO: renamed from: e */
    public final String f14832e;

    /* JADX INFO: renamed from: f */
    public final hm0 f14833f;

    public yb3(String str, String str2, Intent intent, hm0 hm0Var, zb3 zb3Var) {
        do0.m2304g(str);
        this.f14828a = str;
        this.f14833f = hm0Var;
        do0.m2304g(str2);
        do0.m2306i(intent);
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        do0.m2304g(stringExtra);
        Uri.Builder builderBuildUpon = Uri.parse(zb3Var.zzc(stringExtra)).buildUpon();
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendPath("getProjectConfig").appendQueryParameter("key", stringExtra).appendQueryParameter("androidPackageName", str);
        do0.m2306i(str2);
        builderAppendQueryParameter.appendQueryParameter("sha1Cert", str2);
        this.f14829b = builderBuildUpon.build().toString();
        this.f14830c = new WeakReference(zb3Var);
        this.f14831d = zb3Var.mo1724a(intent, str, str2);
        this.f14832e = intent.getStringExtra("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8799a(String str) {
        try {
            String host = new URI("https://" + str).getHost();
            return host != null && (host.endsWith("firebaseapp.com") || host.endsWith("web.app"));
        } catch (URISyntaxException e) {
            f14827g.m2578b(hl0.m3743h("Error parsing URL for auth domain check: ", str, ". ", e.getMessage()), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m8800c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[128];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onPostExecute(xb3 xb3Var) {
        String str;
        String str2;
        Uri.Builder builder;
        zb3 zb3Var = (zb3) this.f14830c.get();
        if (xb3Var != null) {
            str = xb3Var.f14319a;
            str2 = xb3Var.f14320b;
        } else {
            str = null;
            str2 = null;
        }
        if (zb3Var == null) {
            f14827g.m2578b("An error has occurred: the handler reference has returned null.", new Object[0]);
        } else if (TextUtils.isEmpty(str) || (builder = this.f14831d) == null) {
            zb3Var.mo1725c(mb1.m5288F(str2));
        } else {
            builder.authority(str);
            zb3Var.mo1727h(builder.build(), this.f14828a, FirebaseAuth.getInstance(this.f14833f).f2407p);
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        String strM9284F;
        e31 e31Var = f14827g;
        try {
            try {
                URL url = new URL(this.f14829b);
                zb3 zb3Var = (zb3) this.f14830c.get();
                HttpURLConnection httpURLConnectionMo1726e = zb3Var.mo1726e(url);
                httpURLConnectionMo1726e.addRequestProperty("Content-Type", "application/json; charset=UTF-8");
                httpURLConnectionMo1726e.setConnectTimeout(10000);
                httpURLConnectionMo1726e.setReadTimeout(60000);
                new ya3(zb3Var.zza(), this.f14833f, "X" + Integer.toString(dv1.m2399b().f3199b)).m8780c(httpURLConnectionMo1726e);
                int responseCode = httpURLConnectionMo1726e.getResponseCode();
                if (responseCode != 200) {
                    try {
                        if (httpURLConnectionMo1726e.getResponseCode() >= 400) {
                            InputStream errorStream = httpURLConnectionMo1726e.getErrorStream();
                            strM9284F = errorStream == null ? "WEB_INTERNAL_ERROR:Could not retrieve the authDomain for this project but did not receive an error response from the network request. Please try again." : zx0.m9284F(new String(m8800c(errorStream)));
                        } else {
                            strM9284F = null;
                        }
                    } catch (IOException e) {
                        Log.w(e31Var.f3316b, e31Var.m2579c("Error parsing error message from response body in getErrorMessageFromBody. ".concat(e.toString()), new Object[0]));
                    }
                    e31Var.m2578b("Error getting project config. Failed with " + strM9284F + " " + responseCode, new Object[0]);
                    xb3 xb3Var = new xb3();
                    xb3Var.f14320b = strM9284F;
                    return xb3Var;
                }
                c61 c61Var = new c61(1);
                c61Var.m1312b(new String(m8800c(httpURLConnectionMo1726e.getInputStream())));
                String str = this.f14832e;
                boolean zIsEmpty = TextUtils.isEmpty(str);
                ArrayList arrayList = c61Var.f1579b;
                if (!zIsEmpty) {
                    if (arrayList.contains(str)) {
                        xb3 xb3Var2 = new xb3();
                        xb3Var2.f14319a = str;
                        return xb3Var2;
                    }
                    xb3 xb3Var3 = new xb3();
                    xb3Var3.f14320b = "UNAUTHORIZED_DOMAIN";
                    return xb3Var3;
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str2 = (String) obj;
                    if (m8799a(str2)) {
                        xb3 xb3Var4 = new xb3();
                        xb3Var4.f14319a = str2;
                        return xb3Var4;
                    }
                }
                return null;
            } catch (IOException e2) {
                e31Var.m2578b("IOException occurred: ".concat(String.valueOf(e2.getMessage())), new Object[0]);
                return null;
            }
        } catch (ib3 e3) {
            e31Var.m2578b("ConversionException encountered: ".concat(String.valueOf(e3.getMessage())), new Object[0]);
            return null;
        } catch (NullPointerException e4) {
            e31Var.m2578b("Null pointer encountered: ".concat(String.valueOf(e4.getMessage())), new Object[0]);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ void onCancelled(Object obj) {
        onPostExecute(null);
    }
}
