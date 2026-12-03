package p000;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class lo3 {

    /* JADX INFO: renamed from: b */
    public static final lo3 f7379b = new lo3();

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f7380a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final void m5114a(gi3 gi3Var, Class cls) throws GeneralSecurityException {
        gi3 gi3Var2 = (gi3) this.f7380a.putIfAbsent(cls, gi3Var);
        if (gi3Var2 == null || gi3Var2.equals(gi3Var)) {
            return;
        }
        xv2.m8669l("Different key creator for parameters class already inserted");
    }
}
