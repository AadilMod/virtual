package p000;

import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class tx1 extends ue1 {

    /* JADX INFO: renamed from: b */
    public static final boolean f12562b;

    static {
        Logger logger = x01.f14169a;
        f12562b = sj0.m7294a("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST", false);
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: a */
    public final String mo1027a() {
        return "pick_first";
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: b */
    public final v41 mo1028b(f40 f40Var) {
        return f12562b ? new px1(f40Var) : new sx1(f40Var);
    }

    @Override // p000.ue1
    /* JADX INFO: renamed from: c */
    public final up1 mo1029c(Map map) {
        try {
            Boolean boolM2083m = cy0.m2083m(map, "shuffleAddressList");
            return new up1(f12562b ? new lx1(boolM2083m) : new qx1(boolM2083m));
        } catch (RuntimeException e) {
            return new up1(ak2.f309n.m241g(e).m242h("Failed parsing configuration for pick_first"));
        }
    }
}
