package p000;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class gf3 implements cc3 {

    /* JADX INFO: renamed from: c */
    public static final gf3 f4473c;

    /* JADX INFO: renamed from: d */
    public static final gf3 f4474d;

    /* JADX INFO: renamed from: e */
    public static final gf3 f4475e;

    /* JADX INFO: renamed from: f */
    public static final gf3 f4476f;

    /* JADX INFO: renamed from: m */
    public static final gf3 f4477m;

    /* JADX INFO: renamed from: n */
    public static final gf3 f4478n;

    /* JADX INFO: renamed from: o */
    public static final gf3 f4479o;

    /* JADX INFO: renamed from: p */
    public static final gf3 f4480p;

    /* JADX INFO: renamed from: q */
    public static final gf3 f4481q;

    /* JADX INFO: renamed from: r */
    public static final gf3 f4482r;

    /* JADX INFO: renamed from: s */
    public static final gf3 f4483s;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4484a;

    /* JADX INFO: renamed from: b */
    public String f4485b;

    static {
        int i = 0;
        f4473c = new gf3("ENABLED", i);
        f4474d = new gf3("DISABLED", i);
        f4475e = new gf3("DESTROYED", i);
        int i2 = 1;
        f4476f = new gf3("TINK", i2);
        f4477m = new gf3("CRUNCHY", i2);
        f4478n = new gf3("NO_PREFIX", i2);
        int i3 = 2;
        f4479o = new gf3("TINK", i3);
        f4480p = new gf3("NO_PREFIX", i3);
        int i4 = 3;
        f4481q = new gf3("TINK", i4);
        f4482r = new gf3("CRUNCHY", i4);
        f4483s = new gf3("NO_PREFIX", i4);
    }

    public /* synthetic */ gf3(String str, int i) {
        this.f4484a = i;
        this.f4485b = str;
    }

    /* JADX INFO: renamed from: a */
    public void m3376a(String str) throws ib3 {
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(str).getString("error"));
            jSONObject.getInt("code");
            this.f4485b = jSONObject.getString("message");
        } catch (NullPointerException | JSONException e) {
            Log.e("gf3", "Failed to parse error for string [" + str + "] with exception: " + e.getMessage());
            throw new ib3("Failed to parse error for string [" + str + ']', e);
        }
    }

    public String toString() {
        switch (this.f4484a) {
            case 0:
                return this.f4485b;
            case 1:
                return this.f4485b;
            case 2:
                return this.f4485b;
            case 3:
                return this.f4485b;
            default:
                return super.toString();
        }
    }

    @Override // p000.cc3
    public /* bridge */ /* synthetic */ cc3 zza(String str) throws ib3 {
        m3376a(str);
        return this;
    }
}
