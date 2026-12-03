package p000;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class r21 {

    /* JADX INFO: renamed from: a */
    public static final C0110cl f11333a;

    /* JADX INFO: renamed from: b */
    public static final o11[] f11334b;

    /* JADX INFO: renamed from: c */
    public static final Map f11335c;

    static {
        C0110cl c0110cl = C0110cl.f1730d;
        f11333a = po2.m6533D(":");
        o11 o11Var = new o11(o11.f8812h, "");
        C0110cl c0110cl2 = o11.f8809e;
        o11 o11Var2 = new o11(c0110cl2, "GET");
        o11 o11Var3 = new o11(c0110cl2, "POST");
        C0110cl c0110cl3 = o11.f8810f;
        o11 o11Var4 = new o11(c0110cl3, "/");
        o11 o11Var5 = new o11(c0110cl3, "/index.html");
        C0110cl c0110cl4 = o11.f8811g;
        o11 o11Var6 = new o11(c0110cl4, "http");
        o11 o11Var7 = new o11(c0110cl4, "https");
        C0110cl c0110cl5 = o11.f8808d;
        o11[] o11VarArr = {o11Var, o11Var2, o11Var3, o11Var4, o11Var5, o11Var6, o11Var7, new o11(c0110cl5, "200"), new o11(c0110cl5, "204"), new o11(c0110cl5, "206"), new o11(c0110cl5, "304"), new o11(c0110cl5, "400"), new o11(c0110cl5, "404"), new o11(c0110cl5, "500"), new o11("accept-charset", ""), new o11("accept-encoding", "gzip, deflate"), new o11("accept-language", ""), new o11("accept-ranges", ""), new o11("accept", ""), new o11("access-control-allow-origin", ""), new o11("age", ""), new o11("allow", ""), new o11("authorization", ""), new o11("cache-control", ""), new o11("content-disposition", ""), new o11("content-encoding", ""), new o11("content-language", ""), new o11("content-length", ""), new o11("content-location", ""), new o11("content-range", ""), new o11("content-type", ""), new o11("cookie", ""), new o11("date", ""), new o11("etag", ""), new o11("expect", ""), new o11("expires", ""), new o11("from", ""), new o11("host", ""), new o11("if-match", ""), new o11("if-modified-since", ""), new o11("if-none-match", ""), new o11("if-range", ""), new o11("if-unmodified-since", ""), new o11("last-modified", ""), new o11("link", ""), new o11("location", ""), new o11("max-forwards", ""), new o11("proxy-authenticate", ""), new o11("proxy-authorization", ""), new o11("range", ""), new o11("referer", ""), new o11("refresh", ""), new o11("retry-after", ""), new o11("server", ""), new o11("set-cookie", ""), new o11("strict-transport-security", ""), new o11("transfer-encoding", ""), new o11("user-agent", ""), new o11("vary", ""), new o11("via", ""), new o11("www-authenticate", "")};
        f11334b = o11VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(o11VarArr[i].f8813a)) {
                linkedHashMap.put(o11VarArr[i].f8813a, Integer.valueOf(i));
            }
        }
        f11335c = Collections.unmodifiableMap(linkedHashMap);
    }

    /* JADX INFO: renamed from: a */
    public static void m6890a(C0110cl c0110cl) throws IOException {
        int iMo1437q = c0110cl.mo1437q();
        for (int i = 0; i < iMo1437q; i++) {
            byte bMo1441w = c0110cl.mo1441w(i);
            if (bMo1441w >= 65 && bMo1441w <= 90) {
                qm0.m6795e("PROTOCOL_ERROR response malformed: mixed case name: ".concat(c0110cl.m1432G()));
                return;
            }
        }
    }
}
