package p000;

import android.util.Base64;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class er0 {

    /* JADX INFO: renamed from: a */
    public final String f3629a;

    /* JADX INFO: renamed from: b */
    public final String f3630b;

    /* JADX INFO: renamed from: c */
    public final String f3631c;

    /* JADX INFO: renamed from: d */
    public final List f3632d;

    /* JADX INFO: renamed from: e */
    public final String f3633e;

    /* JADX INFO: renamed from: f */
    public final String f3634f;

    /* JADX INFO: renamed from: g */
    public final String f3635g;

    public er0(String str, String str2, String str3, List list, String str4, String str5) {
        str.getClass();
        this.f3629a = str;
        str2.getClass();
        this.f3630b = str2;
        this.f3631c = str3;
        list.getClass();
        this.f3632d = list;
        this.f3633e = str4;
        this.f3634f = str5;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(str2);
        sb.append("-");
        sb.append(str3);
        sb.append("-");
        sb.append(str4);
        if (str5 != null) {
            int length = str5.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = str5.codePointAt(iCharCount);
                if (!Character.isWhitespace(iCodePointAt)) {
                    sb.append("-VF");
                    break;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
        this.f3635g = sb.toString();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f3629a + ", mProviderPackage: " + this.f3630b + ", mQuery: " + this.f3631c + ", mSystemFont: " + this.f3633e + ", mVariationSettings: " + this.f3634f + ", mCertificates:");
        int i = 0;
        while (true) {
            List list = this.f3632d;
            if (i >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List list2 = (List) list.get(i);
            for (int i2 = 0; i2 < list2.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i++;
        }
    }
}
