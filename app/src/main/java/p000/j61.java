package p000;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aadil.virtual.R;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.aadil.virtual.ui.fragments.mods.AppData;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j61 extends hs0 implements qo1 {

    /* JADX INFO: renamed from: e0 */
    public C0865t7 f6027e0;

    /* JADX INFO: renamed from: f0 */
    public so1 f6028f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f6029g0;

    /* JADX INFO: renamed from: h0 */
    public final nv0 f6030h0 = new nv0(this, 1);

    /* JADX INFO: renamed from: i0 */
    public final i61 f6031i0;

    /* JADX INFO: renamed from: j0 */
    public final i61 f6032j0;

    /* JADX WARN: Type inference failed for: r0v1, types: [i61] */
    /* JADX WARN: Type inference failed for: r0v2, types: [i61] */
    public j61() {
        final int i = 0;
        this.f6031i0 = new tt0(this) { // from class: i61

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ j61 f5396b;

            {
                this.f5396b = this;
            }

            @Override // p000.tt0
            public final Object invoke() {
                int i2 = i;
                fu2 fu2Var = fu2.f4218a;
                j61 j61Var = this.f5396b;
                switch (i2) {
                    case 0:
                        if (j61Var.m3861v()) {
                            j61Var.m4388X();
                        }
                        break;
                    default:
                        if (j61Var.m3861v()) {
                            j61Var.m4388X();
                        }
                        break;
                }
                return fu2Var;
            }
        };
        final int i2 = 1;
        this.f6032j0 = new tt0(this) { // from class: i61

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ j61 f5396b;

            {
                this.f5396b = this;
            }

            @Override // p000.tt0
            public final Object invoke() {
                int i3 = i2;
                fu2 fu2Var = fu2.f4218a;
                j61 j61Var = this.f5396b;
                switch (i3) {
                    case 0:
                        if (j61Var.m3861v()) {
                            j61Var.m4388X();
                        }
                        break;
                    default:
                        if (j61Var.m3861v()) {
                            j61Var.m4388X();
                        }
                        break;
                }
                return fu2Var;
            }
        };
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: D */
    public final View mo2099D(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.fragment_installed, viewGroup, false);
        int i = R.id.btnBrowse;
        MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnBrowse);
        if (materialButton != null) {
            i = R.id.emptyState;
            LinearLayout linearLayout = (LinearLayout) zx0.m9291g(viewInflate, R.id.emptyState);
            if (linearLayout != null) {
                i = R.id.list;
                RecyclerView recyclerView = (RecyclerView) zx0.m9291g(viewInflate, R.id.list);
                if (recyclerView != null) {
                    i = R.id.swipe;
                    SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) zx0.m9291g(viewInflate, R.id.swipe);
                    if (swipeRefreshLayout != null) {
                        i = R.id.tvTitle;
                        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.tvTitle);
                        if (textView != null) {
                            this.f6027e0 = new C0865t7((LinearLayout) viewInflate, materialButton, linearLayout, recyclerView, swipeRefreshLayout, textView);
                            this.f6028f0 = new so1(this);
                            C0865t7 c0865t7 = this.f6027e0;
                            c0865t7.getClass();
                            RecyclerView recyclerView2 = (RecyclerView) c0865t7.f12275d;
                            m3841R();
                            recyclerView2.setLayoutManager(new LinearLayoutManager(1));
                            C0865t7 c0865t8 = this.f6027e0;
                            c0865t8.getClass();
                            RecyclerView recyclerView3 = (RecyclerView) c0865t8.f12275d;
                            so1 so1Var = this.f6028f0;
                            if (so1Var == null) {
                                mb1.m5284A("adapter");
                                throw null;
                            }
                            recyclerView3.setAdapter(so1Var);
                            C0865t7 c0865t9 = this.f6027e0;
                            c0865t9.getClass();
                            ((SwipeRefreshLayout) c0865t9.f12276e).setColorSchemeResources(R.color.accent_button);
                            C0865t7 c0865t10 = this.f6027e0;
                            c0865t10.getClass();
                            ((SwipeRefreshLayout) c0865t10.f12276e).setProgressBackgroundColorSchemeResource(R.color.card_color);
                            C0865t7 c0865t11 = this.f6027e0;
                            c0865t11.getClass();
                            ((SwipeRefreshLayout) c0865t11.f12276e).setOnRefreshListener(new C1084z4(this, 25));
                            C0865t7 c0865t12 = this.f6027e0;
                            c0865t12.getClass();
                            ((MaterialButton) c0865t12.f12273b).setOnClickListener(new ViewOnClickListenerC1061yi(this, 4));
                            C0865t7 c0865t13 = this.f6027e0;
                            c0865t13.getClass();
                            LinearLayout linearLayout2 = (LinearLayout) c0865t13.f12272a;
                            linearLayout2.getClass();
                            return linearLayout2;
                        }
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: F */
    public final void mo986F() {
        this.f6027e0 = null;
        this.f5166L = true;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: L */
    public final void mo990L() {
        this.f5166L = true;
        FirebaseAuth.getInstance().m1720d(this.f6030h0);
        h61.INSTANCE.getClass();
        h61.m3628b(this.f6031i0);
        x03.INSTANCE.getClass();
        x03.m8435c(this.f6032j0);
        C1015x9.INSTANCE.getClass();
        if (C1015x9.m8496d().isEmpty()) {
            m4387W(false);
        } else {
            m4388X();
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: M */
    public final void mo991M() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        firebaseAuth.f2394c.remove(this.f6030h0);
        h61.INSTANCE.getClass();
        h61.m3637k(this.f6031i0);
        x03.INSTANCE.getClass();
        x03.m8440h(this.f6032j0);
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: W */
    public final void m4387W(boolean z) {
        if (this.f6029g0) {
            return;
        }
        this.f6029g0 = true;
        C0865t7 c0865t7 = this.f6027e0;
        if (c0865t7 != null) {
            ((SwipeRefreshLayout) c0865t7.f12276e).setRefreshing(true);
        }
        C1015x9 c1015x9 = C1015x9.INSTANCE;
        C0782r c0782r = new C0782r(this, 9);
        c1015x9.getClass();
        C1015x9.m8498f(z, c0782r);
    }

    /* JADX INFO: renamed from: X */
    public final void m4388X() {
        C0865t7 c0865t7 = this.f6027e0;
        if (c0865t7 == null) {
            return;
        }
        C1015x9.INSTANCE.getClass();
        List listM8496d = C1015x9.m8496d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM8496d) {
            h61 h61Var = h61.INSTANCE;
            String packageName = ((AppData) obj).getPackageName();
            h61Var.getClass();
            if (h61.m3631e(packageName)) {
                arrayList.add(obj);
            }
        }
        so1 so1Var = this.f6028f0;
        if (so1Var == null) {
            mb1.m5284A("adapter");
            throw null;
        }
        so1Var.m7338g(cy0.m2078g(arrayList, false));
        so1 so1Var2 = this.f6028f0;
        if (so1Var2 == null) {
            mb1.m5284A("adapter");
            throw null;
        }
        so1Var2.f12078e = FirebaseAuth.getInstance().m1721e() != null;
        so1Var2.f11826a.m7419c(0, "state", so1Var2.mo3434a());
        ((TextView) c0865t7.f12277f).setText("Installed (" + arrayList.size() + ")");
        ((LinearLayout) c0865t7.f12274c).setVisibility((!arrayList.isEmpty() || this.f6029g0) ? 8 : 0);
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: a */
    public final void mo4389a(AppData appData) {
        appData.getClass();
        ks0 ks0VarM3852m = m3852m();
        if (ks0VarM3852m != null) {
            po2.f10421d.m6540J(ks0VarM3852m, appData);
        }
    }

    @Override // p000.qo1
    /* JADX INFO: renamed from: e */
    public final void mo4390e(AppData appData) {
        appData.getClass();
        ks0 ks0VarM3852m = m3852m();
        MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
        if (mainActivity != null) {
            String tag = appData.getTag();
            tag.getClass();
            wv0 wv0Var = new wv0();
            Bundle bundle = new Bundle();
            bundle.putString("tag", tag);
            wv0Var.m3844U(bundle);
            mainActivity.m1486s(wv0Var, "detail");
        }
    }
}
