package p000;

import android.view.View;
import com.google.android.material.switchmaterial.SwitchMaterial;

/* JADX INFO: renamed from: wy */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC1003wy implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14146a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ry0 f14147b;

    public /* synthetic */ ViewOnClickListenerC1003wy(ry0 ry0Var, int i) {
        this.f14146a = i;
        this.f14147b = ry0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f14146a;
        ry0 ry0Var = this.f14147b;
        switch (i) {
            case 0:
                ((SwitchMaterial) ry0Var.f11745e).toggle();
                break;
            default:
                ((SwitchMaterial) ry0Var.f11745e).toggle();
                break;
        }
    }
}
