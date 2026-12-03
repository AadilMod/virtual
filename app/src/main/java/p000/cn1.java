package p000;

import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class cn1 {

    /* JADX INFO: renamed from: d */
    public static final BitSet f1766d;

    /* JADX INFO: renamed from: a */
    public final String f1767a;

    /* JADX INFO: renamed from: b */
    public final byte[] f1768b;

    /* JADX INFO: renamed from: c */
    public final Object f1769c;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
            bitSet.set(c);
        }
        for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
            bitSet.set(c2);
        }
        f1766d = bitSet;
    }

    public cn1(Object obj, String str, boolean z) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        wx0.m8388l(lowerCase, "name");
        wx0.m8383g("token must have at least 1 tchar", !lowerCase.isEmpty());
        if (lowerCase.equals("connection")) {
            fn1.f4068c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        for (int i = 0; i < lowerCase.length(); i++) {
            char cCharAt = lowerCase.charAt(i);
            if ((!z || cCharAt != ':' || i != 0) && !f1766d.get(cCharAt)) {
                pt1.m6581o(lt2.m5146B("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
                throw null;
            }
        }
        this.f1767a = lowerCase;
        this.f1768b = lowerCase.getBytes(StandardCharsets.US_ASCII);
        this.f1769c = obj;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo298a(byte[] bArr);

    /* JADX INFO: renamed from: b */
    public abstract byte[] mo299b(Object obj);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f1767a.equals(((cn1) obj).f1767a);
    }

    public final int hashCode() {
        return this.f1767a.hashCode();
    }

    public final String toString() {
        return li2.m5071l(new StringBuilder("Key{name='"), this.f1767a, "'}");
    }
}
