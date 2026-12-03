package p000;

import android.content.DialogInterface;
import android.webkit.WebView;
import com.aadil.virtual.helper.MaxHeightScrollView;

/* JADX INFO: renamed from: n9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnDismissListenerC0635n9 implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8294a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8295b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8296c;

    public /* synthetic */ DialogInterfaceOnDismissListenerC0635n9(int i, Object obj, Object obj2) {
        this.f8294a = i;
        this.f8295b = obj;
        this.f8296c = obj2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.f8294a;
        Object obj = this.f8296c;
        Object obj2 = this.f8295b;
        switch (i) {
            case 0:
                tt0 tt0Var = (tt0) obj;
                if (!((t52) obj2).f12256a) {
                    tt0Var.invoke();
                }
                break;
            case 1:
                WebView webView = (WebView) obj;
                try {
                    ((MaxHeightScrollView) ((my0) obj2).f8105b).removeView(webView);
                    webView.destroy();
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                jv2 jv2Var = (jv2) obj2;
                if (jv2Var.f6422f0 == ((DialogC0608mj) obj)) {
                    jv2Var.f6422f0 = null;
                }
                break;
        }
    }
}
