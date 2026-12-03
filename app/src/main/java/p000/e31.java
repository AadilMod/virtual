package p000;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class e31 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3315a = 0;

    /* JADX INFO: renamed from: b */
    public String f3316b;

    /* JADX INFO: renamed from: c */
    public String f3317c;

    /* JADX INFO: renamed from: d */
    public int f3318d;

    public e31(String str, String[] strArr) {
        String string;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str2 : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str2);
            }
            sb.append("] ");
            string = sb.toString();
        }
        this.f3317c = string;
        this.f3316b = str;
        int length = str.length();
        Object[] objArr = {str, 23};
        if (!(length <= 23)) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        int i = 2;
        while (i <= 7 && !Log.isLoggable(this.f3316b, i)) {
            i++;
        }
        this.f3318d = i;
    }

    /* JADX INFO: renamed from: a */
    public void m2577a(String str, Exception exc, Object... objArr) {
        Log.e(this.f3316b, m2579c(str, objArr), exc);
    }

    /* JADX INFO: renamed from: b */
    public void m2578b(String str, Object... objArr) {
        Log.e(this.f3316b, m2579c(str, objArr));
    }

    /* JADX INFO: renamed from: c */
    public String m2579c(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f3317c.concat(str);
    }

    /* JADX INFO: renamed from: d */
    public void m2580d(String str, Object... objArr) {
        if (this.f3318d <= 2) {
            m2579c(str, objArr);
        }
    }

    public String toString() {
        switch (this.f3315a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append(this.f3316b);
                sb.append("://");
                int i = -1;
                if (this.f3317c.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f3317c);
                    sb.append(']');
                } else {
                    sb.append(this.f3317c);
                }
                int i2 = this.f3318d;
                if (i2 == -1) {
                    String str = this.f3316b;
                    if (str.equals("http")) {
                        i2 = 80;
                    } else {
                        i2 = str.equals("https") ? 443 : -1;
                    }
                }
                String str2 = this.f3316b;
                if (str2.equals("http")) {
                    i = 80;
                } else if (str2.equals("https")) {
                    i = 443;
                }
                if (i2 != i) {
                    sb.append(':');
                    sb.append(i2);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ e31() {
    }
}
