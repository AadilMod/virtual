package p000;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class yw1 implements zw1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ fx1 f15141a;

    public yw1(fx1 fx1Var) {
        this.f15141a = fx1Var;
    }

    @Override // p000.zw1
    /* JADX INFO: renamed from: a */
    public final void mo7097a(Map map) {
        s31 s31Var = this.f15141a.f4282y;
        String str = (String) map.get("s");
        if (str.equals("ok")) {
            return;
        }
        String str2 = (String) map.get("d");
        if (s31Var.m7184K()) {
            s31Var.m7205p(li2.m5069j("Failed to send stats: ", str, " (message: ", str2, ")"), null, new Object[0]);
        }
    }
}
