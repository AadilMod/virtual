package p000;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: renamed from: i3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0446i3 extends vr0 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f5345p = 0;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ View f5346q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0446i3(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f5346q = actionMenuItemView;
    }

    @Override // p000.vr0
    /* JADX INFO: renamed from: b */
    public final qg2 mo3641b() {
        C0518k3 c0518k3;
        int i = this.f5345p;
        View view = this.f5346q;
        switch (i) {
            case 0:
                AbstractC0481j3 abstractC0481j3 = ((ActionMenuItemView) view).f426t;
                if (abstractC0481j3 == null || (c0518k3 = ((C0555l3) abstractC0481j3).f7042a.f10098A) == null) {
                    return null;
                }
                return c0518k3.m6214a();
            default:
                C0518k3 c0518k4 = ((C0629n3) view).f8163d.f10122z;
                if (c0518k4 == null) {
                    return null;
                }
                return c0518k4.m6214a();
        }
    }

    @Override // p000.vr0
    /* JADX INFO: renamed from: c */
    public final boolean mo3642c() {
        qg2 qg2VarMo3641b;
        int i = this.f5345p;
        View view = this.f5346q;
        switch (i) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                dl1 dl1Var = actionMenuItemView.f424r;
                return dl1Var != null && dl1Var.mo309a(actionMenuItemView.f421o) && (qg2VarMo3641b = mo3641b()) != null && qg2VarMo3641b.mo5359a();
            default:
                ((C0629n3) view).f8163d.m6401n();
                return true;
        }
    }

    @Override // p000.vr0
    /* JADX INFO: renamed from: d */
    public boolean mo3962d() {
        switch (this.f5345p) {
            case 1:
                C0711p3 c0711p3 = ((C0629n3) this.f5346q).f8163d;
                if (c0711p3.f10099B != null) {
                    return false;
                }
                c0711p3.m6399c();
                return true;
            default:
                return super.mo3962d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0446i3(C0629n3 c0629n3, C0629n3 c0629n4) {
        super(c0629n4);
        this.f5346q = c0629n3;
    }
}
