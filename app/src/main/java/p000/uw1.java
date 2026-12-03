package p000;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uw1 implements zw1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f13021a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fx1 f13022b;

    public uw1(fx1 fx1Var, boolean z) {
        this.f13022b = fx1Var;
        this.f13021a = z;
    }

    @Override // p000.zw1
    /* JADX INFO: renamed from: a */
    public final void mo7097a(Map map) {
        String str = (String) map.get("s");
        boolean zEquals = str.equals("ok");
        fx1 fx1Var = this.f13022b;
        s31 s31Var = fx1Var.f4282y;
        if (zEquals) {
            fx1Var.f4265h = ax1.f1035e;
            fx1Var.f4254C = 0;
            fx1Var.m3183i(this.f13021a);
            return;
        }
        fx1Var.f4274q = null;
        fx1Var.f4275r = true;
        l72 l72Var = fx1Var.f4258a;
        l72Var.getClass();
        l72Var.m4998n(AbstractC0364fw.f4237c, Boolean.FALSE);
        s31Var.m7205p(li2.m5069j("Authentication failed: ", str, " (", (String) map.get("d"), ")"), null, new Object[0]);
        fx1Var.f4264g.m7361a(2);
        if (str.equals("invalid_token")) {
            int i = fx1Var.f4254C + 1;
            fx1Var.f4254C = i;
            if (i >= 3) {
                ba2 ba2Var = fx1Var.f4283z;
                ba2Var.f1225i = ba2Var.f1220d;
                s31Var.m7197a0("Provided authentication credentials are invalid. This usually indicates your FirebaseApp instance was not initialized correctly. Make sure your google-services.json file has the correct firebase_url and api_key. You can re-download google-services.json from https://console.firebase.google.com/.");
            }
        }
    }
}
