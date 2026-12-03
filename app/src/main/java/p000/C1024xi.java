package p000;

import com.aadil.virtual.helper.BootActivity;

/* JADX INFO: renamed from: xi */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1024xi implements vt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14422a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BootActivity f14423b;

    public /* synthetic */ C1024xi(BootActivity bootActivity, int i) {
        this.f14422a = i;
        this.f14423b = bootActivity;
    }

    @Override // p000.vt0
    public final Object invoke(Object obj) {
        int i = this.f14422a;
        BootActivity bootActivity = this.f14423b;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                int i2 = BootActivity.f1811d;
                return Integer.valueOf((int) (iIntValue * bootActivity.getResources().getDisplayMetrics().density));
            default:
                String str = (String) obj;
                int i3 = BootActivity.f1811d;
                str.getClass();
                bootActivity.runOnUiThread(new RunnableC0553l1(8, bootActivity, str));
                return fu2.f4218a;
        }
    }
}
