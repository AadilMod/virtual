package p000;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public class b90 extends hs0 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: e0 */
    public final y80 f1197e0;

    /* JADX INFO: renamed from: f0 */
    public final z80 f1198f0;

    /* JADX INFO: renamed from: g0 */
    public int f1199g0;

    /* JADX INFO: renamed from: h0 */
    public int f1200h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f1201i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f1202j0;

    /* JADX INFO: renamed from: k0 */
    public int f1203k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f1204l0;

    /* JADX INFO: renamed from: m0 */
    public final ja2 f1205m0;

    /* JADX INFO: renamed from: n0 */
    public Dialog f1206n0;

    /* JADX INFO: renamed from: o0 */
    public boolean f1207o0;

    /* JADX INFO: renamed from: p0 */
    public boolean f1208p0;

    /* JADX INFO: renamed from: q0 */
    public boolean f1209q0;

    /* JADX INFO: renamed from: r0 */
    public boolean f1210r0;

    public b90() {
        new RunnableC0479j1(this, 9);
        this.f1197e0 = new y80(this);
        this.f1198f0 = new z80(this);
        this.f1199g0 = 0;
        this.f1200h0 = 0;
        this.f1201i0 = true;
        this.f1202j0 = true;
        this.f1203k0 = -1;
        this.f1205m0 = new ja2(this, 15);
        this.f1210r0 = false;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: B */
    public final void mo984B(Context context) {
        Object obj;
        super.mo984B(context);
        lp1 lp1Var = this.f5179Y;
        lp1Var.getClass();
        lp1.m5115a("observeForever");
        ja2 ja2Var = this.f1205m0;
        ke1 ke1Var = new ke1(lp1Var, ja2Var);
        dc2 dc2Var = lp1Var.f7390b;
        ac2 ac2VarMo2216a = dc2Var.mo2216a(ja2Var);
        if (ac2VarMo2216a != null) {
            obj = ac2VarMo2216a.f177b;
        } else {
            ac2 ac2Var = new ac2(ja2Var, ke1Var);
            dc2Var.f2922d++;
            ac2 ac2Var2 = dc2Var.f2920b;
            if (ac2Var2 == null) {
                dc2Var.f2919a = ac2Var;
                dc2Var.f2920b = ac2Var;
            } else {
                ac2Var2.f178c = ac2Var;
                ac2Var.f179d = ac2Var2;
                dc2Var.f2920b = ac2Var;
            }
            obj = null;
        }
        me1 me1Var = (me1) obj;
        if (me1Var instanceof le1) {
            pt1.m6581o("Cannot add the same observer with different lifecycles");
            return;
        }
        if (me1Var == null) {
            ke1Var.m5326a(true);
        }
        if (this.f1209q0) {
            return;
        }
        this.f1208p0 = false;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: C */
    public final void mo985C(Bundle bundle) {
        super.mo985C(bundle);
        new Handler();
        this.f1202j0 = this.f5158D == 0;
        if (bundle != null) {
            this.f1199g0 = bundle.getInt("android:style", 0);
            this.f1200h0 = bundle.getInt("android:theme", 0);
            this.f1201i0 = bundle.getBoolean("android:cancelable", true);
            this.f1202j0 = bundle.getBoolean("android:showsDialog", this.f1202j0);
            this.f1203k0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: F */
    public final void mo986F() {
        this.f5166L = true;
        Dialog dialog = this.f1206n0;
        if (dialog != null) {
            this.f1207o0 = true;
            dialog.setOnDismissListener(null);
            this.f1206n0.dismiss();
            if (!this.f1208p0) {
                onDismiss(this.f1206n0);
            }
            this.f1206n0 = null;
            this.f1210r0 = false;
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: G */
    public final void mo987G() {
        this.f5166L = true;
        if (!this.f1209q0 && !this.f1208p0) {
            this.f1208p0 = true;
        }
        this.f5179Y.mo5121g(this.f1205m0);
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: H */
    public final LayoutInflater mo988H(Bundle bundle) {
        LayoutInflater layoutInflaterMo988H = super.mo988H(bundle);
        boolean z = this.f1202j0;
        if (z && !this.f1204l0) {
            if (z && !this.f1210r0) {
                try {
                    this.f1204l0 = true;
                    Dialog dialogMo994W = mo994W();
                    this.f1206n0 = dialogMo994W;
                    if (this.f1202j0) {
                        int i = this.f1199g0;
                        if (i == 1 || i == 2) {
                            dialogMo994W.requestWindowFeature(1);
                        } else if (i == 3) {
                            Window window = dialogMo994W.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                            dialogMo994W.requestWindowFeature(1);
                        }
                        Context contextM3854o = m3854o();
                        if (contextM3854o != null) {
                            this.f1206n0.setOwnerActivity((Activity) contextM3854o);
                        }
                        this.f1206n0.setCancelable(this.f1201i0);
                        this.f1206n0.setOnCancelListener(this.f1197e0);
                        this.f1206n0.setOnDismissListener(this.f1198f0);
                        this.f1210r0 = true;
                    } else {
                        this.f1206n0 = null;
                    }
                    this.f1204l0 = false;
                } catch (Throwable th) {
                    this.f1204l0 = false;
                    throw th;
                }
            }
            if (at0.m668F(2)) {
                toString();
            }
            Dialog dialog = this.f1206n0;
            if (dialog != null) {
                return layoutInflaterMo988H.cloneInContext(dialog.getContext());
            }
        } else if (at0.m668F(2)) {
            toString();
        }
        return layoutInflaterMo988H;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: K */
    public final void mo989K(Bundle bundle) {
        Dialog dialog = this.f1206n0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.f1199g0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.f1200h0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.f1201i0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.f1202j0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.f1203k0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: L */
    public final void mo990L() {
        this.f5166L = true;
        Dialog dialog = this.f1206n0;
        if (dialog != null) {
            this.f1207o0 = false;
            dialog.show();
            View decorView = this.f1206n0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: M */
    public final void mo991M() {
        this.f5166L = true;
        Dialog dialog = this.f1206n0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: N */
    public final void mo992N(Bundle bundle) {
        Bundle bundle2;
        this.f5166L = true;
        if (this.f1206n0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1206n0.onRestoreInstanceState(bundle2);
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: O */
    public final void mo993O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo993O(layoutInflater, viewGroup, bundle);
        if (this.f5168N != null || this.f1206n0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1206n0.onRestoreInstanceState(bundle2);
    }

    /* JADX INFO: renamed from: W */
    public Dialog mo994W() {
        if (at0.m668F(3)) {
            toString();
        }
        return new DialogC0738pu(m3841R(), this.f1200h0);
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: j */
    public final ay0 mo995j() {
        return new a90(this, new ds0(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.f1207o0) {
            return;
        }
        if (at0.m668F(3)) {
            toString();
        }
        if (this.f1208p0) {
            return;
        }
        this.f1208p0 = true;
        this.f1209q0 = false;
        Dialog dialog = this.f1206n0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f1206n0.dismiss();
        }
        this.f1207o0 = true;
        if (this.f1203k0 >= 0) {
            at0 at0VarM3857r = m3857r();
            int i = this.f1203k0;
            if (i < 0) {
                pt1.m6581o(hl0.m3740e(i, "Bad id: "));
                return;
            } else {
                at0VarM3857r.m718w(new zs0(at0VarM3857r, i, 1), true);
                this.f1203k0 = -1;
                return;
            }
        }
        C0641nf c0641nf = new C0641nf(m3857r());
        c0641nf.f8428p = true;
        at0 at0Var = this.f5202y;
        if (at0Var != null && at0Var != c0641nf.f8429q) {
            C0933v1.m7856c(this, "Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        } else {
            c0641nf.m5614b(new lt0(3, this));
            c0641nf.m5616d(true);
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: z */
    public final void mo996z() {
        this.f5166L = true;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
