package p000;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v12 implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13083a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SharedPreferences f13084b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f13085c;

    public /* synthetic */ v12(SharedPreferences sharedPreferences, String str, int i) {
        this.f13083a = i;
        this.f13084b = sharedPreferences;
        this.f13085c = str;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        int i = this.f13083a;
        fu2 fu2Var = fu2.f4218a;
        String str = this.f13085c;
        SharedPreferences sharedPreferences = this.f13084b;
        switch (i) {
            case 0:
                sharedPreferences.edit().putBoolean("sub_" + str, true).apply();
                break;
            default:
                sharedPreferences.edit().remove("launch_".concat(str)).remove("sub_".concat(str)).apply();
                break;
        }
        return fu2Var;
    }
}
