package p000;

import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class sf3 {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArrayList f11957a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public static qn3 m7277a(String str) {
        for (qn3 qn3Var : f11957a) {
            qn3Var.getClass();
            if (str.toLowerCase(Locale.US).startsWith("android-keystore://")) {
                return qn3Var;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(str)));
    }
}
