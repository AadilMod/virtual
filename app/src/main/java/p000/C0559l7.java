package p000;

import android.window.OnBackInvokedCallback;

/* JADX INFO: renamed from: l7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0559l7 implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7091a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7092b;

    public /* synthetic */ C0559l7(Object obj, int i) {
        this.f7091a = i;
        this.f7092b = obj;
    }

    public final void onBackInvoked() {
        int i = this.f7091a;
        Object obj = this.f7092b;
        switch (i) {
            case 0:
                ((LayoutInflaterFactory2C0752q7) obj).m6663B();
                break;
            case 1:
                ((dj1) obj).mo1559a();
                break;
            case 2:
                ((fu1) obj).m7579a();
                break;
            default:
                ((lr2) obj).run();
                break;
        }
    }
}
