package p000;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class w21 {

    /* JADX INFO: renamed from: a */
    public static final Logger f13700a = Logger.getLogger(t21.class.getName());

    /* JADX INFO: renamed from: b */
    public static final C0110cl f13701b;

    static {
        C0110cl c0110cl = C0110cl.f1730d;
        f13701b = po2.m6533D("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    }

    /* JADX INFO: renamed from: a */
    public static int m8126a(m42 m42Var) {
        return (m42Var.readByte() & 255) | ((m42Var.readByte() & 255) << 16) | ((m42Var.readByte() & 255) << 8);
    }

    /* JADX INFO: renamed from: b */
    public static int m8127b(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        m8128c("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static void m8128c(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(Locale.US, str, objArr));
    }
}
