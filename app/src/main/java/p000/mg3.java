package p000;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class mg3 implements ue0, vy1, bc3 {

    /* JADX INFO: renamed from: c */
    public static final mg3 f7772c;

    /* JADX INFO: renamed from: d */
    public static final mg3 f7773d;

    /* JADX INFO: renamed from: e */
    public static final mg3 f7774e;

    /* JADX INFO: renamed from: f */
    public static final mg3 f7775f;

    /* JADX INFO: renamed from: m */
    public static final mg3 f7776m;

    /* JADX INFO: renamed from: n */
    public static final mg3 f7777n;

    /* JADX INFO: renamed from: o */
    public static final mg3 f7778o;

    /* JADX INFO: renamed from: p */
    public static final mg3 f7779p;

    /* JADX INFO: renamed from: q */
    public static final mg3 f7780q;

    /* JADX INFO: renamed from: r */
    public static final mg3 f7781r;

    /* JADX INFO: renamed from: s */
    public static final mg3 f7782s;

    /* JADX INFO: renamed from: t */
    public static final mg3 f7783t;

    /* JADX INFO: renamed from: u */
    public static final mg3 f7784u;

    /* JADX INFO: renamed from: v */
    public static final mg3 f7785v;

    /* JADX INFO: renamed from: w */
    public static final mg3 f7786w;

    /* JADX INFO: renamed from: x */
    public static final mg3 f7787x;

    /* JADX INFO: renamed from: y */
    public static final mg3 f7788y;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7789a;

    /* JADX INFO: renamed from: b */
    public String f7790b;

    static {
        int i = 0;
        boolean z = false;
        f7772c = new mg3(i, "UNKNOWN_KEYMATERIAL", z);
        f7773d = new mg3(i, "SYMMETRIC", z);
        f7774e = new mg3(i, "ASYMMETRIC_PRIVATE", z);
        f7775f = new mg3(i, "ASYMMETRIC_PUBLIC", z);
        f7776m = new mg3(i, "REMOTE", z);
        int i2 = 1;
        f7777n = new mg3(i2, "TINK", z);
        f7778o = new mg3(i2, "CRUNCHY", z);
        f7779p = new mg3(i2, "NO_PREFIX", z);
        int i3 = 2;
        f7780q = new mg3(i3, "ASSUME_AES_GCM", z);
        f7781r = new mg3(i3, "ASSUME_XCHACHA20POLY1305", z);
        f7782s = new mg3(i3, "ASSUME_CHACHA20POLY1305", z);
        f7783t = new mg3(i3, "ASSUME_AES_CTR_HMAC", z);
        f7784u = new mg3(i3, "ASSUME_AES_EAX", z);
        f7785v = new mg3(i3, "ASSUME_AES_GCM_SIV", z);
        int i4 = 3;
        f7786w = new mg3(i4, "TINK", z);
        f7787x = new mg3(i4, "CRUNCHY", z);
        f7788y = new mg3(i4, "NO_PREFIX", z);
    }

    public mg3(String str, int i) {
        this.f7789a = i;
        switch (i) {
            case 10:
                do0.m2304g(str);
                this.f7790b = str;
                break;
            default:
                str.getClass();
                this.f7790b = str;
                break;
        }
    }

    @Override // p000.ue0
    /* JADX INFO: renamed from: f */
    public boolean mo5340f(CharSequence charSequence, int i, int i2, tt2 tt2Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.f7790b)) {
            return true;
        }
        tt2Var.f12531c = (tt2Var.f12531c & 3) | 4;
        return false;
    }

    @Override // p000.vy1
    public boolean test(Object obj) {
        String str = this.f7790b;
        if (obj != str) {
            return obj != null && obj.equals(str);
        }
        return true;
    }

    public String toString() {
        switch (this.f7789a) {
            case 0:
                return this.f7790b;
            case 1:
                return this.f7790b;
            case 2:
                return this.f7790b;
            case 3:
                return this.f7790b;
            case 4:
                return this.f7790b;
            default:
                return super.toString();
        }
    }

    @Override // p000.bc3
    public String zza() throws JSONException {
        switch (this.f7789a) {
            case 10:
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("grantType", "refresh_token");
                jSONObject.put("refreshToken", this.f7790b);
                return jSONObject.toString();
            default:
                JSONObject jSONObject2 = new JSONObject();
                String str = this.f7790b;
                if (!TextUtils.isEmpty(str)) {
                    jSONObject2.put("tenantId", str);
                }
                if (!TextUtils.isEmpty("CLIENT_TYPE_ANDROID")) {
                    jSONObject2.put("clientType", "CLIENT_TYPE_ANDROID");
                }
                if (!TextUtils.isEmpty("RECAPTCHA_ENTERPRISE")) {
                    jSONObject2.put("recaptchaVersion", "RECAPTCHA_ENTERPRISE");
                }
                return jSONObject2.toString();
        }
    }

    public /* synthetic */ mg3(int i, String str, boolean z) {
        this.f7789a = i;
        this.f7790b = str;
    }

    @Override // p000.ue0
    /* JADX INFO: renamed from: c */
    public Object mo5339c() {
        return this;
    }
}
