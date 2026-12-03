package p000;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.aadil.virtual.data.model.AppLinks;
import com.aadil.virtual.ui.fragments.mods.AppData;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ov0 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9968a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ wv0 f9969b;

    public /* synthetic */ ov0(wv0 wv0Var, int i) {
        this.f9968a = i;
        this.f9969b = wv0Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f9968a;
        fu2 fu2Var = fu2.f4218a;
        wv0 wv0Var = this.f9969b;
        switch (i) {
            case 0:
                C0598m9.INSTANCE.getClass();
                AppLinks appLinksM5277i = C0598m9.m5277i();
                String strResolve = appLinksM5277i.resolve(appLinksM5277i.getApp());
                if (!al2.m260O(strResolve)) {
                    Intent type = new Intent("android.intent.action.SEND").setType("text/plain");
                    AppData appData = wv0Var.f14106f0;
                    String name = appData != null ? appData.getName() : null;
                    if (name == null) {
                        name = "";
                    }
                    Intent intentPutExtra = type.putExtra("android.intent.extra.TEXT", hl0.m3743h("Download ", name, " Mod with various mod features: ", strResolve));
                    intentPutExtra.getClass();
                    wv0Var.m3845V(Intent.createChooser(intentPutExtra, "Share"));
                } else {
                    Context contextM3854o = wv0Var.m3854o();
                    if (contextM3854o != null) {
                        Toast.makeText(contextM3854o, "Share link not available", 1).show();
                    }
                }
                break;
            case 1:
                if (wv0Var.m3861v()) {
                    wv0Var.m8360Z();
                }
                break;
            default:
                if (wv0Var.m3861v()) {
                    wv0Var.m8360Z();
                }
                break;
        }
        return fu2Var;
    }
}
