package p000;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class s43 {

    /* JADX INFO: renamed from: a */
    public static final Logger f11828a = Logger.getLogger("okio.Okio");

    /* JADX INFO: renamed from: a */
    public static final boolean m7218a(AssertionError assertionError) {
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? al2.m253H(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }
}
