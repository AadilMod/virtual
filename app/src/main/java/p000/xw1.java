package p000;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class xw1 implements zw1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ cx1 f14602a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fx1 f14603b;

    public xw1(fx1 fx1Var, cx1 cx1Var) {
        this.f14603b = fx1Var;
        this.f14602a = cx1Var;
    }

    @Override // p000.zw1
    /* JADX INFO: renamed from: a */
    public final void mo7097a(Map map) {
        String str = (String) map.get("s");
        boolean zEquals = str.equals("ok");
        fx1 fx1Var = this.f14603b;
        cx1 cx1Var = this.f14602a;
        if (zEquals) {
            Map map2 = (Map) map.get("d");
            if (map2.containsKey("w")) {
                List list = (List) map2.get("w");
                ex1 ex1Var = cx1Var.f2746b;
                if (list.contains("no_index")) {
                    String str2 = "\".indexOn\": \"" + ex1Var.f3691b.get("i") + '\"';
                    s31 s31Var = fx1Var.f4282y;
                    StringBuilder sbM5073n = li2.m5073n("Using an unspecified index. Your data will be downloaded and filtered on the client. Consider adding '", str2, "' at ");
                    sbM5073n.append(xx0.m8684n(ex1Var.f3690a));
                    sbM5073n.append(" to your security and Firebase Database rules for better performance");
                    s31Var.m7197a0(sbM5073n.toString());
                }
            }
        }
        HashMap map3 = fx1Var.f4273p;
        ex1 ex1Var2 = cx1Var.f2746b;
        ev1 ev1Var = cx1Var.f2745a;
        if (((cx1) map3.get(ex1Var2)) == cx1Var) {
            if (str.equals("ok")) {
                ev1Var.mo2197a(null, null);
            } else {
                fx1Var.m3180f(cx1Var.f2746b);
                ev1Var.mo2197a(str, (String) map.get("d"));
            }
        }
    }
}
