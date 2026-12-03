package p000;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.aadil.virtual.R;

/* JADX INFO: renamed from: pu */
/* JADX INFO: loaded from: classes.dex */
public class DialogC0738pu extends Dialog implements hc1, rc2 {

    /* JADX INFO: renamed from: a */
    public jc1 f10509a;

    /* JADX INFO: renamed from: b */
    public final ev1 f10510b;

    /* JADX INFO: renamed from: c */
    public final io2 f10511c;

    /* JADX INFO: renamed from: d */
    public final io2 f10512d;

    public DialogC0738pu(Context context, int i) {
        super(context, i);
        this.f10510b = new ev1(new qc2(this, new C0331f(this, 13)), 19);
        final int i2 = 0;
        this.f10511c = new io2(new tt0(this) { // from class: ou

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DialogC0738pu f9963b;

            {
                this.f9963b = this;
            }

            @Override // p000.tt0
            public final Object invoke() {
                int i3 = i2;
                DialogC0738pu dialogC0738pu = this.f9963b;
                switch (i3) {
                    case 0:
                        m90 m90Var = new m90();
                        dialogC0738pu.m6590c().m5468a().f6955c.m4061g(m90Var);
                        return m90Var;
                    default:
                        return new mu1(new RunnableC0590m1(dialogC0738pu, 11));
                }
            }
        });
        final int i3 = 1;
        this.f10512d = new io2(new tt0(this) { // from class: ou

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DialogC0738pu f9963b;

            {
                this.f9963b = this;
            }

            @Override // p000.tt0
            public final Object invoke() {
                int i4 = i3;
                DialogC0738pu dialogC0738pu = this.f9963b;
                switch (i4) {
                    case 0:
                        m90 m90Var = new m90();
                        dialogC0738pu.m6590c().m5468a().f6955c.m4061g(m90Var);
                        return m90Var;
                    default:
                        return new mu1(new RunnableC0590m1(dialogC0738pu, 11));
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m6589a(DialogC0738pu dialogC0738pu) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        m6591d();
        super.addContentView(view, layoutParams);
    }

    @Override // p000.rc2
    /* JADX INFO: renamed from: b */
    public final ev1 mo3846b() {
        return (ev1) this.f10510b.f3683c;
    }

    /* JADX INFO: renamed from: c */
    public final mu1 m6590c() {
        return (mu1) this.f10512d.m4182a();
    }

    /* JADX INFO: renamed from: d */
    public final void m6591d() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        Window window4 = getWindow();
        window4.getClass();
        View decorView4 = window4.getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // p000.hc1
    /* JADX INFO: renamed from: i */
    public final jc1 mo3682i() {
        jc1 jc1Var = this.f10509a;
        if (jc1Var != null) {
            return jc1Var;
        }
        jc1 jc1Var2 = new jc1(this);
        this.f10509a = jc1Var2;
        return jc1Var2;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((m90) this.f10511c.m4182a()).m7579a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            mu1 mu1VarM6590c = m6590c();
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            mu1VarM6590c.m5469b(onBackInvokedDispatcher);
        }
        this.f10510b.m2822F(bundle);
        jc1 jc1Var = this.f10509a;
        if (jc1Var == null) {
            jc1Var = new jc1(this);
            this.f10509a = jc1Var;
        }
        jc1Var.m4448d(vb1.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.f10510b.m2823G(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        jc1 jc1Var = this.f10509a;
        if (jc1Var == null) {
            jc1Var = new jc1(this);
            this.f10509a = jc1Var;
        }
        jc1Var.m4448d(vb1.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        jc1 jc1Var = this.f10509a;
        if (jc1Var == null) {
            jc1Var = new jc1(this);
            this.f10509a = jc1Var;
        }
        jc1Var.m4448d(vb1.ON_DESTROY);
        this.f10509a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        m6591d();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        m6591d();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        m6591d();
        super.setContentView(view, layoutParams);
    }
}
