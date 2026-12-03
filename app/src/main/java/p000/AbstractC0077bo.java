package p000;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: bo */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0077bo {

    /* JADX INFO: renamed from: a */
    public static final Charset f1357a;

    /* JADX INFO: renamed from: b */
    public static final Charset f1358b;

    /* JADX INFO: renamed from: c */
    public static final Charset f1359c;

    /* JADX INFO: renamed from: d */
    public static final Charset f1360d;

    /* JADX INFO: renamed from: e */
    public static volatile Charset f1361e;

    /* JADX INFO: renamed from: f */
    public static volatile Charset f1362f;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        charsetForName.getClass();
        f1357a = charsetForName;
        Charset.forName("UTF-16").getClass();
        Charset charsetForName2 = Charset.forName("UTF-16BE");
        charsetForName2.getClass();
        f1358b = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16LE");
        charsetForName3.getClass();
        f1359c = charsetForName3;
        Charset.forName("US-ASCII").getClass();
        Charset charsetForName4 = Charset.forName("ISO-8859-1");
        charsetForName4.getClass();
        f1360d = charsetForName4;
    }
}
