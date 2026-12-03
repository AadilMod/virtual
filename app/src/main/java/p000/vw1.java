package p000;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class vw1 implements zw1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f13630a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f13631b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ dx1 f13632c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ d82 f13633d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ fx1 f13634e;

    public vw1(fx1 fx1Var, String str, long j, dx1 dx1Var, d82 d82Var) {
        this.f13634e = fx1Var;
        this.f13630a = str;
        this.f13631b = j;
        this.f13632c = dx1Var;
        this.f13633d = d82Var;
    }

    @Override // p000.zw1
    /* JADX INFO: renamed from: a */
    public final void mo7097a(Map map) {
        fx1 fx1Var = this.f13634e;
        HashMap map2 = fx1Var.f4271n;
        s31 s31Var = fx1Var.f4282y;
        if (s31Var.m7184K()) {
            s31Var.m7205p(this.f13630a + " response: " + map, null, new Object[0]);
        }
        long j = this.f13631b;
        if (((dx1) map2.get(Long.valueOf(j))) == this.f13632c) {
            map2.remove(Long.valueOf(j));
            String str = (String) map.get("s");
            boolean zEquals = str.equals("ok");
            d82 d82Var = this.f13633d;
            if (zEquals) {
                d82Var.mo2197a(null, null);
            } else {
                d82Var.mo2197a(str, (String) map.get("d"));
            }
        } else if (s31Var.m7184K()) {
            s31Var.m7205p("Ignoring on complete for put " + j + " because it was removed already.", null, new Object[0]);
        }
        fx1Var.m3176b();
    }
}
