package p000;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: dl */
/* JADX INFO: loaded from: classes.dex */
public final class C0280dl {

    /* JADX INFO: renamed from: c */
    public static final String f3029c;

    /* JADX INFO: renamed from: d */
    public static final Set f3030d;

    /* JADX INFO: renamed from: e */
    public static final C0280dl f3031e;

    /* JADX INFO: renamed from: f */
    public static final C0280dl f3032f;

    /* JADX INFO: renamed from: a */
    public final String f3033a;

    /* JADX INFO: renamed from: b */
    public final String f3034b;

    static {
        String strM3365v = gf2.m3365v("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f3029c = strM3365v;
        String strM3365v2 = gf2.m3365v("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strM3365v3 = gf2.m3365v("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f3030d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new uf0("proto"), new uf0("json"))));
        f3031e = new C0280dl(strM3365v, null);
        f3032f = new C0280dl(strM3365v2, strM3365v3);
    }

    public C0280dl(String str, String str2) {
        this.f3033a = str;
        this.f3034b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C0280dl m2276a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            pt1.m6581o("Version marker missing from extras");
            return null;
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            pt1.m6581o("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            pt1.m6581o("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = strArrSplit[1];
        return new C0280dl(str2, str3.isEmpty() ? null : str3);
    }
}
