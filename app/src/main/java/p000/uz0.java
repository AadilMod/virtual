package p000;

import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uz0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13059a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ i01 f13060b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f13061c;

    public /* synthetic */ uz0(i01 i01Var, String str, int i) {
        this.f13059a = i;
        this.f13060b = i01Var;
        this.f13061c = str;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f13059a;
        fu2 fu2Var = fu2.f4218a;
        String str = this.f13061c;
        i01 i01Var = this.f13060b;
        switch (i) {
            case 0:
                C0463il c0463il = i01Var.f5308e0;
                c0463il.getClass();
                ((TextView) c0463il.f5650h).setText(str);
                break;
            case 1:
                i01Var.m3926e0(1, str);
                break;
            case 2:
                C0463il c0463il2 = i01Var.f5308e0;
                c0463il2.getClass();
                ((TextView) c0463il2.f5650h).setText(str);
                break;
            default:
                C0463il c0463il3 = i01Var.f5308e0;
                c0463il3.getClass();
                ((TextView) c0463il3.f5650h).setText(str);
                break;
        }
        return fu2Var;
    }
}
