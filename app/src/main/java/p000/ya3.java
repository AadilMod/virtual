package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ya3 implements fc3, Continuation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14815a;

    /* JADX INFO: renamed from: b */
    public Object f14816b;

    /* JADX INFO: renamed from: c */
    public Object f14817c;

    /* JADX INFO: renamed from: d */
    public Object f14818d;

    /* JADX INFO: renamed from: e */
    public Object f14819e;

    public ya3(int i) {
        this.f14815a = i;
        switch (i) {
            case 6:
                this.f14817c = null;
                this.f14816b = null;
                this.f14818d = null;
                this.f14819e = gf3.f4478n;
                break;
            case 7:
                this.f14817c = null;
                this.f14816b = null;
                this.f14818d = null;
                this.f14819e = mg3.f7779p;
                break;
            case 8:
                break;
            case 9:
                this.f14817c = new HashMap();
                this.f14816b = new HashMap();
                this.f14818d = new HashMap();
                this.f14819e = new HashMap();
                break;
            case 10:
                this.f14817c = null;
                this.f14816b = null;
                this.f14818d = null;
                this.f14819e = ji3.f6214q;
                break;
            default:
                this.f14817c = null;
                this.f14816b = null;
                this.f14818d = null;
                this.f14819e = null;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m8778a() {
        this.f14816b = 12;
    }

    /* JADX INFO: renamed from: b */
    public void m8779b(int i) {
        if (i != 12 && i != 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i)));
        }
        this.f14816b = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: c */
    public void m8780c(HttpURLConnection httpURLConnection) {
        x11 x11Var;
        String str;
        hm0 hm0Var = (hm0) this.f14819e;
        String strConcat = String.valueOf((String) this.f14816b).concat("/FirebaseCore-Android");
        if (((q70) this.f14818d) == null) {
            Context context = (Context) this.f14817c;
            this.f14818d = new q70(context, context.getPackageName());
        }
        httpURLConnection.setRequestProperty("X-Android-Package", ((q70) this.f14818d).f10789a);
        httpURLConnection.setRequestProperty("X-Android-Cert", ((q70) this.f14818d).f10790b);
        httpURLConnection.setRequestProperty("Accept-Language", ay0.m749V());
        httpURLConnection.setRequestProperty("X-Client-Version", strConcat);
        httpURLConnection.setRequestProperty("X-Firebase-Locale", null);
        hm0Var.m3763b();
        httpURLConnection.setRequestProperty("X-Firebase-GMPID", hm0Var.f5068c.f13459b);
        gb3 gb3Var = (gb3) hm0Var.m3764c(gb3.class);
        if (gb3Var == null || (x11Var = (x11) gb3Var.f4426c.get()) == null) {
            str = null;
        } else {
            try {
                x40 x40Var = (x40) x11Var;
                str = (String) Tasks.await(!((UserManager) x40Var.f14230b.getSystemService(UserManager.class)).isUserUnlocked() ? Tasks.forResult("") : Tasks.call(x40Var.f14233e, new w40(x40Var, 0)));
            } catch (InterruptedException | ExecutionException e) {
                Log.w("LocalRequestInterceptor", "Unable to get heartbeats: ".concat(String.valueOf(e.getMessage())));
                str = null;
            }
        }
        httpURLConnection.setRequestProperty("X-Firebase-Client", str);
        gb3 gb3Var2 = (gb3) hm0Var.m3764c(gb3.class);
        if (gb3Var2 != null && gb3Var2.f4425b.get() != null) {
            qm0.m6792b();
        } else {
            if (TextUtils.isEmpty(null)) {
                return;
            }
            httpURLConnection.setRequestProperty("X-Firebase-AppCheck", null);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m8781d(int i) {
        switch (this.f14815a) {
            case 6:
                if (i != 16 && i != 24 && i != 32) {
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
                }
                this.f14817c = Integer.valueOf(i);
                return;
            case 7:
                if (i != 16 && i != 24 && i != 32) {
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
                }
                this.f14817c = Integer.valueOf(i);
                return;
            default:
                this.f14817c = Integer.valueOf(i);
                return;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m8782e() {
        switch (this.f14815a) {
            case 6:
                this.f14818d = 16;
                break;
            default:
                this.f14818d = 16;
                break;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m8783f(int i) {
        this.f14816b = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: g */
    public fi3 m8784g() throws GeneralSecurityException {
        z42 z42Var;
        sa3 sa3VarM6555b;
        ki3 ki3Var = (ki3) this.f14817c;
        if (ki3Var == null) {
            xv2.m8669l("Cannot build without parameters");
            return null;
        }
        z42 z42Var2 = (z42) this.f14816b;
        if (z42Var2 == null || (z42Var = (z42) this.f14818d) == null) {
            xv2.m8669l("Cannot build without key material");
            return null;
        }
        if (ki3Var.f6797a != ((sa3) z42Var2.f15249a).f11886a.length) {
            xv2.m8669l("AES key size mismatch");
            return null;
        }
        if (ki3Var.f6798b != ((sa3) z42Var.f15249a).f11886a.length) {
            xv2.m8669l("HMAC key size mismatch");
            return null;
        }
        if (ki3Var.mo1412a() && ((Integer) this.f14819e) == null) {
            xv2.m8669l("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((ki3) this.f14817c).mo1412a() && ((Integer) this.f14819e) != null) {
            xv2.m8669l("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        ji3 ji3Var = ((ki3) this.f14817c).f6801e;
        if (ji3Var == ji3.f6202e) {
            sa3VarM6555b = po3.f10427a;
        } else if (ji3Var == ji3.f6201d) {
            sa3VarM6555b = po3.m6554a(((Integer) this.f14819e).intValue());
        } else {
            if (ji3Var != ji3.f6200c) {
                C0933v1.m7860g("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(ji3Var)));
                return null;
            }
            sa3VarM6555b = po3.m6555b(((Integer) this.f14819e).intValue());
        }
        return new fi3((ki3) this.f14817c, (z42) this.f14816b, (z42) this.f14818d, sa3VarM6555b, (Integer) this.f14819e);
    }

    /* JADX INFO: renamed from: h */
    public pi3 m8785h() {
        Integer num = (Integer) this.f14817c;
        if (num == null) {
            xv2.m8669l("Key size is not set");
            return null;
        }
        if (((Integer) this.f14816b) == null) {
            xv2.m8669l("IV size is not set");
            return null;
        }
        if (((Integer) this.f14818d) == null) {
            xv2.m8669l("Tag size is not set");
            return null;
        }
        int iIntValue = num.intValue();
        int iIntValue2 = ((Integer) this.f14816b).intValue();
        ((Integer) this.f14818d).getClass();
        return new pi3(iIntValue, iIntValue2, (gf3) this.f14819e);
    }

    /* JADX INFO: renamed from: i */
    public si3 m8786i() {
        Integer num = (Integer) this.f14817c;
        if (num == null) {
            xv2.m8669l("Key size is not set");
            return null;
        }
        if (((Integer) this.f14816b) == null) {
            xv2.m8669l("IV size is not set");
            return null;
        }
        if (((Integer) this.f14818d) == null) {
            xv2.m8669l("Tag size is not set");
            return null;
        }
        int iIntValue = num.intValue();
        ((Integer) this.f14816b).getClass();
        ((Integer) this.f14818d).getClass();
        return new si3(iIntValue, (mg3) this.f14819e);
    }

    /* JADX INFO: renamed from: j */
    public dm3 m8787j() throws GeneralSecurityException {
        cm3 cm3Var = (cm3) this.f14817c;
        if (cm3Var == null) {
            xv2.m8669l("HPKE KEM parameter is not set");
            return null;
        }
        bm3 bm3Var = (bm3) this.f14816b;
        if (bm3Var == null) {
            xv2.m8669l("HPKE KDF parameter is not set");
            return null;
        }
        am3 am3Var = (am3) this.f14818d;
        if (am3Var == null) {
            xv2.m8669l("HPKE AEAD parameter is not set");
            return null;
        }
        ji3 ji3Var = (ji3) this.f14819e;
        if (ji3Var == null) {
            xv2.m8669l("HPKE variant is not set");
            return null;
        }
        if (cm3Var != cm3.f1760h || bm3Var == bm3.f1347d) {
            return new dm3(cm3Var, bm3Var, am3Var, ji3Var);
        }
        xv2.m8669l("Only SHA256 KDF is supported with X-Wing KEM");
        return null;
    }

    /* JADX INFO: renamed from: k */
    public vp3 m8788k() throws GeneralSecurityException {
        Integer num = (Integer) this.f14817c;
        if (num == null) {
            xv2.m8669l("key size is not set");
            return null;
        }
        if (((Integer) this.f14816b) == null) {
            xv2.m8669l("tag size is not set");
            return null;
        }
        if (((up3) this.f14818d) == null) {
            xv2.m8669l("hash type is not set");
            return null;
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.f14817c));
        }
        Integer num2 = (Integer) this.f14816b;
        int iIntValue = num2.intValue();
        up3 up3Var = (up3) this.f14818d;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (up3Var == up3.f12916b) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (up3Var == up3.f12917c) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (up3Var == up3.f12918d) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (up3Var == up3.f12919e) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (up3Var != up3.f12920f) {
                xv2.m8669l("unknown hash type; must be SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new vp3(((Integer) this.f14817c).intValue(), ((Integer) this.f14816b).intValue(), (ji3) this.f14819e, (up3) this.f14818d);
    }

    @Override // p000.fc3
    /* JADX INFO: renamed from: l */
    public void mo821l(cc3 cc3Var) {
        ((z42) this.f14819e).m9066q(new kc3((de0) this.f14817c, ((pc3) cc3Var).f10274b, (String) this.f14816b), (sy2) this.f14818d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public va3 m8789m(JSONObject jSONObject) {
        va3 va3Var;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        Object obj;
        Object bs2Var;
        hb3 hb3Var;
        va3 va3Var2 = null;
        try {
            String string = jSONObject.getString("cachedTokenState");
            String string2 = jSONObject.getString("applicationName");
            boolean z = jSONObject.getBoolean("anonymous");
            String string3 = jSONObject.getString("version");
            String str = string3 != null ? string3 : "2";
            JSONArray jSONArray3 = jSONObject.getJSONArray("userInfos");
            int length = jSONArray3.length();
            if (length == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList(length);
            int i = 0;
            while (i < length) {
                va3Var = va3Var2;
                try {
                    try {
                        try {
                            JSONObject jSONObject2 = new JSONObject(jSONArray3.getString(i));
                            arrayList.add(new h83(jSONObject2.optString("userId"), jSONObject2.optString("providerId"), jSONObject2.optString("email"), jSONObject2.optString("phoneNumber"), jSONObject2.optString("displayName"), jSONObject2.optString("photoUrl"), jSONObject2.optBoolean("isEmailVerified"), jSONObject2.optString("rawUserInfo")));
                            i++;
                            va3Var2 = va3Var;
                        } catch (JSONException e) {
                            throw new wa3(e);
                        }
                    } catch (JSONException e2) {
                        e = e2;
                    }
                } catch (ArrayIndexOutOfBoundsException e3) {
                    e = e3;
                } catch (IllegalArgumentException e4) {
                    e = e4;
                } catch (wa3 e5) {
                    e = e5;
                }
            }
            va3 va3Var3 = va3Var2;
            va3 va3Var4 = new va3(hm0.m3759f(string2), arrayList);
            if (!TextUtils.isEmpty(string)) {
                va3Var4.f13239a = pc3.m6446c(string);
            }
            if (!z) {
                va3Var4.f13246n = Boolean.FALSE;
            }
            va3Var4.f13245m = str;
            if (jSONObject.has("userMetadata")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("userMetadata");
                if (jSONObject3 == null) {
                    hb3Var = va3Var3;
                } else {
                    try {
                        hb3Var = new hb3(jSONObject3.getLong("lastSignInTimestamp"), jSONObject3.getLong("creationTimestamp"));
                    } catch (JSONException unused) {
                        hb3Var = va3Var3;
                    }
                }
                if (hb3Var != 0) {
                    va3Var4.f13247o = hb3Var;
                }
            }
            if (jSONObject.has("userMultiFactorInfo") && (jSONArray2 = jSONObject.getJSONArray("userMultiFactorInfo")) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObject4 = new JSONObject(jSONArray2.getString(i2));
                    String strOptString = jSONObject4.optString("factorIdKey");
                    if (!"phone".equals(strOptString)) {
                        if (!Objects.equals(strOptString, "totp")) {
                            obj = va3Var3;
                        } else {
                            if (!jSONObject4.has("enrollmentTimestamp")) {
                                throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a TotpMultiFactorInfo instance.");
                            }
                            long jOptLong = jSONObject4.optLong("enrollmentTimestamp");
                            if (jSONObject4.opt("totpInfo") == null) {
                                throw new IllegalArgumentException("A totpInfo is required to build a TotpMultiFactorInfo instance.");
                            }
                            bs2Var = new bs2(jSONObject4.optString("uid"), jSONObject4.optString("displayName"), jOptLong, new uc3());
                        }
                        arrayList2.add(obj);
                    } else {
                        if (!jSONObject4.has("enrollmentTimestamp")) {
                            throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a PhoneMultiFactorInfo instance.");
                        }
                        bs2Var = new hx1(jSONObject4.optString("uid"), jSONObject4.optString("displayName"), jSONObject4.optLong("enrollmentTimestamp"), jSONObject4.optString("phoneNumber"));
                    }
                    obj = bs2Var;
                    arrayList2.add(obj);
                }
                va3Var4.m7966g(arrayList2);
            }
            if (jSONObject.has("passkeyInfo") && (jSONArray = jSONObject.getJSONArray("passkeyInfo")) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    arrayList3.add(de3.m2238d(new JSONObject(jSONArray.getString(i3))));
                }
                va3Var4.f13251s = arrayList3;
            }
            return va3Var4;
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException | JSONException | wa3 e6) {
            e = e6;
            va3Var = null;
        }
        Log.wtf(((e31) this.f14819e).f3316b, e);
        return va3Var;
    }

    /* JADX INFO: renamed from: n */
    public String m8790n(String str) {
        String str2;
        String string = ((SharedPreferences) this.f14818d).getString(str, null);
        if (string == null) {
            return null;
        }
        if (!string.startsWith("ENCRYPTED:")) {
            return string;
        }
        ig3 ig3VarM4094a = ig3.m4094a((Context) this.f14817c, (String) this.f14816b);
        String strSubstring = string.substring(10);
        ig3VarM4094a.getClass();
        my0 my0Var = ig3VarM4094a.f5529b;
        if (my0Var == null) {
            Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to decrypt data");
            return null;
        }
        try {
            synchronized (my0Var) {
                str2 = new String(((ve3) my0Var.m5493O().m7381I(zh3.f15547a, ve3.class)).mo2779a(Base64.decode(strSubstring, 2), null), StandardCharsets.UTF_8);
            }
            return str2;
        } catch (IllegalArgumentException | GeneralSecurityException e) {
            Log.e("FirebearStorageCryptoHelper", "Exception encountered while decrypting bytes:\n".concat(String.valueOf(e.getMessage())));
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public void m8791o(String str, String str2) {
        String strEncodeToString;
        ig3 ig3VarM4094a = ig3.m4094a((Context) this.f14817c, (String) this.f14816b);
        ig3VarM4094a.getClass();
        do0.m2306i(str2);
        my0 my0Var = ig3VarM4094a.f5529b;
        String str3 = null;
        if (my0Var != null) {
            try {
                synchronized (my0Var) {
                    try {
                        strEncodeToString = Base64.encodeToString(((ve3) my0Var.m5493O().m7381I(zh3.f15547a, ve3.class)).mo2780b(str2.getBytes(StandardCharsets.UTF_8), null), 2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                str3 = strEncodeToString;
            } catch (GeneralSecurityException e) {
                Log.e("FirebearStorageCryptoHelper", "Exception encountered while encrypting bytes:\n".concat(String.valueOf(e.getMessage())));
            }
        } else {
            Log.e("FirebearStorageCryptoHelper", "KeysetManager failed to initialize - unable to encrypt data");
        }
        if (str3 != null) {
            SharedPreferences sharedPreferences = (SharedPreferences) this.f14818d;
            sharedPreferences.edit().putString(str, "ENCRYPTED:".concat(str3)).apply();
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        ry0 ry0Var;
        ry0 ry0Var2;
        switch (this.f14815a) {
            case 2:
                RecaptchaAction recaptchaAction = (RecaptchaAction) this.f14817c;
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f14818d;
                String str = (String) this.f14816b;
                s82 s82Var = (s82) this.f14819e;
                if (task.isSuccessful()) {
                    return Tasks.forResult(task.getResult());
                }
                Exception exception = task.getException();
                do0.m2306i(exception);
                SparseArray sparseArray = wb3.f13815a;
                if (!(exception instanceof nm0) || !((nm0) exception).f8534a.endsWith("MISSING_RECAPTCHA_TOKEN")) {
                    Log.e("RecaptchaCallWrapper", "Initial task failed for action " + String.valueOf(recaptchaAction) + "with exception - " + exception.getMessage());
                    return Tasks.forException(exception);
                }
                if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
                    "Falling back to recaptcha enterprise flow for action ".concat(String.valueOf(recaptchaAction));
                }
                synchronized (firebaseAuth) {
                    ry0Var = firebaseAuth.f2401j;
                }
                if (ry0Var == null) {
                    ry0 ry0Var3 = new ry0(firebaseAuth.f2392a, firebaseAuth);
                    synchronized (firebaseAuth) {
                        firebaseAuth.f2401j = ry0Var3;
                    }
                }
                synchronized (firebaseAuth) {
                    ry0Var2 = firebaseAuth.f2401j;
                }
                return ry0Var2.m7150i(str, Boolean.FALSE, recaptchaAction).continueWithTask(s82Var).continueWithTask(new ya3(str, ry0Var2, recaptchaAction, s82Var));
            default:
                String str2 = (String) this.f14816b;
                if (task.isSuccessful()) {
                    return task;
                }
                Exception exception2 = task.getException();
                do0.m2306i(exception2);
                SparseArray sparseArray2 = wb3.f13815a;
                if (!(exception2 instanceof nm0) || !((nm0) exception2).f8534a.endsWith("INVALID_RECAPTCHA_TOKEN")) {
                    return task;
                }
                if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
                    "Invalid token - Refreshing Recaptcha Enterprise config and fetching new token for tenant ".concat(String.valueOf(str2));
                }
                return ((ry0) this.f14817c).m7150i(str2, Boolean.TRUE, (RecaptchaAction) this.f14818d).continueWithTask((s82) this.f14819e);
        }
    }

    @Override // p000.fc3
    public void zza(String str) {
        ((sy2) this.f14818d).zzh(mb1.m5288F(str));
    }

    public /* synthetic */ ya3(RecaptchaAction recaptchaAction, FirebaseAuth firebaseAuth, String str, s82 s82Var) {
        this.f14815a = 2;
        this.f14817c = recaptchaAction;
        this.f14818d = firebaseAuth;
        this.f14816b = str;
        this.f14819e = s82Var;
    }

    public ya3(String str, ry0 ry0Var, RecaptchaAction recaptchaAction, s82 s82Var) {
        this.f14815a = 3;
        this.f14816b = str;
        this.f14817c = ry0Var;
        this.f14818d = recaptchaAction;
        this.f14819e = s82Var;
    }

    public ya3(z42 z42Var, de0 de0Var, String str, sy2 sy2Var) {
        this.f14815a = 0;
        this.f14817c = de0Var;
        this.f14816b = str;
        this.f14818d = sy2Var;
        Objects.requireNonNull(z42Var);
        this.f14819e = z42Var;
    }

    public ya3(Context context, hm0 hm0Var, String str) {
        this.f14815a = 1;
        do0.m2306i(context);
        this.f14817c = context;
        do0.m2306i(hm0Var);
        this.f14819e = hm0Var;
        this.f14816b = "Android/Fallback/".concat(str);
    }

    public ya3(Context context, String str) {
        this.f14815a = 4;
        do0.m2306i(context);
        do0.m2304g(str);
        this.f14816b = str;
        Context applicationContext = context.getApplicationContext();
        this.f14817c = applicationContext;
        this.f14818d = applicationContext.getSharedPreferences("com.google.firebase.auth.api.Store.".concat(str), 0);
        this.f14819e = new e31("StorageHelpers", new String[0]);
    }

    public ya3(ip3 ip3Var) {
        this.f14815a = 9;
        this.f14817c = new HashMap(ip3Var.f5721a);
        this.f14816b = new HashMap(ip3Var.f5722b);
        this.f14818d = new HashMap(ip3Var.f5723c);
        this.f14819e = new HashMap(ip3Var.f5724d);
    }
}
