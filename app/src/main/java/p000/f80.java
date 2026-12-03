package p000;

import android.view.View;
import com.aadil.virtual.data.model.AppLinks;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f80 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3821a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ s80 f3822b;

    public /* synthetic */ f80(s80 s80Var, int i) {
        this.f3821a = i;
        this.f3822b = s80Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f3821a;
        s80 s80Var = this.f3822b;
        switch (i) {
            case 0:
                s80Var.m7227a0();
                break;
            case 1:
                s80Var.m7223W();
                break;
            case 2:
                s80Var.m7223W();
                break;
            case 3:
                s80Var.m7227a0();
                break;
            case 4:
                ae0.m158j(s80Var.m3840Q(), "folder_special", "Grant access to all files", "All files access lets the app read your libraries from several folders at the same time. Each game then remembers its own folder, so you don't need to select the folder again every time you switch to a game whose library is in a different folder.", "On the next screen, turn on \"Allow access to manage all files\" for Aadil Virtual, then come back.", new C0829s9("Grant access", new k80(s80Var, 3)), null, "Not now", null, null, null, 16192);
                break;
            default:
                C0598m9.INSTANCE.getClass();
                AppLinks appLinksM5277i = C0598m9.m5277i();
                String strResolve = appLinksM5277i.resolve(appLinksM5277i.getDevDocs());
                if (!al2.m260O(strResolve)) {
                    do0.m2317y(s80Var.m3841R(), strResolve);
                } else {
                    s80Var.m7228d0("Documentation link not available");
                }
                break;
        }
    }
}
