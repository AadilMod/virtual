package p000;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class qa3 extends ThreadLocal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rn1 f10825a;

    public qa3(rn1 rn1Var) {
        this.f10825a = rn1Var;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        try {
            ja2 ja2Var = ja2.f6092o;
            rn1 rn1Var = this.f10825a;
            String str = (String) rn1Var.f11605a;
            List list = Collections.EMPTY_LIST;
            Mac mac = (Mac) ja2Var.m4424E(str);
            mac.init((SecretKeySpec) rn1Var.f11608d);
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
