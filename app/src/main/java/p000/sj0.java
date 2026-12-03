package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class sj0 {

    /* JADX INFO: renamed from: a */
    public static final boolean f11984a = m7294a("GRPC_ENABLE_RFC3986_URIS", true);

    /* JADX INFO: renamed from: a */
    public static boolean m7294a(String str, boolean z) {
        String strTrim = System.getenv(str);
        if (strTrim == null) {
            strTrim = System.getProperty(str);
        }
        if (strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (z) {
            return AbstractC0694on.m6247o(strTrim) || Boolean.parseBoolean(strTrim);
        }
        return !AbstractC0694on.m6247o(strTrim) && Boolean.parseBoolean(strTrim);
    }
}
