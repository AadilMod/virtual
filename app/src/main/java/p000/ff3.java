package p000;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class ff3 {

    /* JADX INFO: renamed from: a */
    public static final e31 f3914a = new e31("GetTokenResultFactory", new String[0]);

    /* JADX INFO: renamed from: a */
    public static ix0 m3055a(String str) {
        Map map;
        try {
            map = hf3.m3703b(str);
        } catch (wa3 e) {
            f3914a.m2577a("Error parsing token claims", e, new Object[0]);
            map = new HashMap();
        }
        ix0 ix0Var = new ix0();
        ix0Var.f5861a = str;
        ix0Var.f5862b = map;
        return ix0Var;
    }
}
