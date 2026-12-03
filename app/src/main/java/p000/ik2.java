package p000;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ik2 {

    /* JADX INFO: renamed from: c */
    public static final ReentrantLock f5635c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public static ik2 f5636d;

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f5637a = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f5638b;

    public ik2(Context context) {
        this.f5638b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    /* JADX INFO: renamed from: a */
    public static ik2 m4136a(Context context) {
        do0.m2306i(context);
        ReentrantLock reentrantLock = f5635c;
        reentrantLock.lock();
        try {
            if (f5636d == null) {
                f5636d = new ik2(context.getApplicationContext());
            }
            return f5636d;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: f */
    public static final String m4137f(String str, String str2) {
        StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public final GoogleSignInAccount m4138b() {
        String strM4141e;
        String strM4141e2 = m4141e("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strM4141e2) && (strM4141e = m4141e(m4137f("googleSignInAccount", strM4141e2))) != null) {
            try {
                return GoogleSignInAccount.m1496c(strM4141e);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m4139c(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        do0.m2306i(googleSignInAccount);
        do0.m2306i(googleSignInOptions);
        String str = googleSignInAccount.f1851n;
        m4140d("defaultGoogleSignInAccount", str);
        String strM4137f = m4137f("googleSignInAccount", str);
        JSONObject jSONObject = new JSONObject();
        try {
            String str2 = googleSignInAccount.f1844a;
            if (str2 != null) {
                jSONObject.put("id", str2);
            }
            String str3 = googleSignInAccount.f1845b;
            if (str3 != null) {
                jSONObject.put("tokenId", str3);
            }
            String str4 = googleSignInAccount.f1846c;
            if (str4 != null) {
                jSONObject.put("email", str4);
            }
            String str5 = googleSignInAccount.f1847d;
            if (str5 != null) {
                jSONObject.put("displayName", str5);
            }
            String str6 = googleSignInAccount.f1853p;
            if (str6 != null) {
                jSONObject.put("givenName", str6);
            }
            String str7 = googleSignInAccount.f1854q;
            if (str7 != null) {
                jSONObject.put("familyName", str7);
            }
            Uri uri = googleSignInAccount.f1848e;
            if (uri != null) {
                jSONObject.put("photoUrl", uri.toString());
            }
            String str8 = googleSignInAccount.f1849f;
            if (str8 != null) {
                jSONObject.put("serverAuthCode", str8);
            }
            jSONObject.put("expirationTime", googleSignInAccount.f1850m);
            jSONObject.put("obfuscatedIdentifier", str);
            JSONArray jSONArray = new JSONArray();
            List list = googleSignInAccount.f1852o;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, kj2.f6807c);
            int i = 0;
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.f1888b);
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            m4140d(strM4137f, jSONObject.toString());
            String strM4137f2 = m4137f("googleSignInOptions", str);
            String str9 = googleSignInOptions.f1868n;
            String str10 = googleSignInOptions.f1867m;
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList arrayList = googleSignInOptions.f1862b;
                Collections.sort(arrayList, GoogleSignInOptions.f1860u);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jSONArray2.put(((Scope) obj).f1888b);
                }
                jSONObject2.put("scopes", jSONArray2);
                Account account = googleSignInOptions.f1863c;
                if (account != null) {
                    jSONObject2.put("accountName", account.name);
                }
                jSONObject2.put("idTokenRequested", googleSignInOptions.f1864d);
                jSONObject2.put("forceCodeForRefreshToken", googleSignInOptions.f1866f);
                jSONObject2.put("serverAuthRequested", googleSignInOptions.f1865e);
                if (!TextUtils.isEmpty(str10)) {
                    jSONObject2.put("serverClientId", str10);
                }
                if (!TextUtils.isEmpty(str9)) {
                    jSONObject2.put("hostedDomain", str9);
                }
                m4140d(strM4137f2, jSONObject2.toString());
            } catch (JSONException e) {
                qm0.m6797h(e);
            }
        } catch (JSONException e2) {
            qm0.m6797h(e2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4140d(String str, String str2) {
        ReentrantLock reentrantLock = this.f5637a;
        reentrantLock.lock();
        try {
            this.f5638b.edit().putString(str, str2).apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m4141e(String str) {
        ReentrantLock reentrantLock = this.f5637a;
        reentrantLock.lock();
        try {
            return this.f5638b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
