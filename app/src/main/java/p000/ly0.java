package p000;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class ly0 implements na1 {

    /* JADX INFO: renamed from: b */
    public final r11 f7553b;

    /* JADX INFO: renamed from: c */
    public final URL f7554c;

    /* JADX INFO: renamed from: d */
    public final String f7555d;

    /* JADX INFO: renamed from: e */
    public String f7556e;

    /* JADX INFO: renamed from: f */
    public URL f7557f;

    /* JADX INFO: renamed from: g */
    public volatile byte[] f7558g;

    /* JADX INFO: renamed from: h */
    public int f7559h;

    public ly0(String str, r11 r11Var) {
        this.f7554c = null;
        if (TextUtils.isEmpty(str)) {
            pt1.m6581o("Must not be null or empty");
            throw null;
        }
        this.f7555d = str;
        f40.m2929f(r11Var, "Argument must not be null");
        this.f7553b = r11Var;
    }

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        if (this.f7558g == null) {
            this.f7558g = m5202c().getBytes(na1.f8329a);
        }
        messageDigest.update(this.f7558g);
    }

    /* JADX INFO: renamed from: c */
    public final String m5202c() {
        String str = this.f7555d;
        if (str != null) {
            return str;
        }
        URL url = this.f7554c;
        f40.m2929f(url, "Argument must not be null");
        return url.toString();
    }

    /* JADX INFO: renamed from: d */
    public final URL m5203d() {
        if (this.f7557f == null) {
            if (TextUtils.isEmpty(this.f7556e)) {
                String string = this.f7555d;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.f7554c;
                    f40.m2929f(url, "Argument must not be null");
                    string = url.toString();
                }
                this.f7556e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$[]");
            }
            this.f7557f = new URL(this.f7556e);
        }
        return this.f7557f;
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        if (obj instanceof ly0) {
            ly0 ly0Var = (ly0) obj;
            if (m5202c().equals(ly0Var.m5202c()) && this.f7553b.equals(ly0Var.f7553b)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.na1
    public final int hashCode() {
        if (this.f7559h == 0) {
            int iHashCode = m5202c().hashCode();
            this.f7559h = iHashCode;
            this.f7559h = this.f7553b.hashCode() + (iHashCode * 31);
        }
        return this.f7559h;
    }

    public final String toString() {
        return m5202c();
    }

    public ly0(URL url) {
        ib1 ib1Var = r11.f11324a;
        f40.m2929f(url, "Argument must not be null");
        this.f7554c = url;
        this.f7555d = null;
        f40.m2929f(ib1Var, "Argument must not be null");
        this.f7553b = ib1Var;
    }
}
