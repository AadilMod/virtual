package p000;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class aq3 {

    /* JADX INFO: renamed from: a */
    public static final p53 f936a;

    /* JADX INFO: renamed from: b */
    public static final so3 f937b;

    /* JADX INFO: renamed from: c */
    public static final qo3 f938c;

    /* JADX INFO: renamed from: d */
    public static final ao3 f939d;

    /* JADX INFO: renamed from: e */
    public static final yn3 f940e;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ks3 ks3Var = ks3.SHA1;
        up3 up3Var = up3.f12916b;
        map.put(ks3Var, up3Var);
        map2.put(up3Var, ks3Var);
        ks3 ks3Var2 = ks3.SHA224;
        up3 up3Var2 = up3.f12917c;
        map.put(ks3Var2, up3Var2);
        map2.put(up3Var2, ks3Var2);
        ks3 ks3Var3 = ks3.SHA256;
        up3 up3Var3 = up3.f12918d;
        map.put(ks3Var3, up3Var3);
        map2.put(up3Var3, ks3Var3);
        ks3 ks3Var4 = ks3.SHA384;
        up3 up3Var4 = up3.f12919e;
        map.put(ks3Var4, up3Var4);
        map2.put(up3Var4, ks3Var4);
        ks3 ks3Var5 = ks3.SHA512;
        up3 up3Var5 = up3.f12920f;
        map.put(ks3Var5, up3Var5);
        map2.put(up3Var5, ks3Var5);
        f936a = new p53(Collections.unmodifiableMap(map), Collections.unmodifiableMap(map2));
        f937b = new so3(vp3.class, new sk3(17));
        f938c = new qo3("type.googleapis.com/google.crypto.tink.HmacKey", new tk3(17));
        f939d = new ao3(op3.class, new uk3(17));
        f940e = new yn3("type.googleapis.com/google.crypto.tink.HmacKey", new rk3(18));
    }

    /* JADX INFO: renamed from: a */
    public static pg3 m606a(ji3 ji3Var) {
        if (ji3Var == ji3.f6214q) {
            return pg3.f10319e;
        }
        if (ji3Var == ji3.f6211n) {
            return pg3.f10317c;
        }
        if (ji3Var == ji3.f6213p) {
            return pg3.f10318d;
        }
        if (ji3Var == ji3.f6212o) {
            return pg3.f10320f;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(ji3Var)));
    }

    /* JADX INFO: renamed from: b */
    public static ji3 m607b(pg3 pg3Var) throws GeneralSecurityException {
        if (pg3Var == pg3.f10319e) {
            return ji3.f6214q;
        }
        if (pg3Var == pg3.f10317c) {
            return ji3.f6211n;
        }
        if (pg3Var == pg3.f10318d) {
            return ji3.f6213p;
        }
        if (pg3Var == pg3.f10320f) {
            return ji3.f6212o;
        }
        throw new GeneralSecurityException("unknown OutputPrefixType: ".concat(String.valueOf(pg3Var)));
    }
}
