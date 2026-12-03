package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aadil.virtual.R;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import com.aadil.virtual.ui.fragments.mods.AppData;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mo1 extends hs0 implements qo1 {

    /* JADX INFO: renamed from: e0 */
    public z10 f7946e0;

    /* JADX INFO: renamed from: f0 */
    public so1 f7947f0;

    /* JADX INFO: renamed from: h0 */
    public boolean f7949h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f7950i0;

    /* JADX INFO: renamed from: k0 */
    public final lo1 f7952k0;

    /* JADX INFO: renamed from: l0 */
    public final lo1 f7953l0;

    /* JADX INFO: renamed from: g0 */
    public String f7948g0 = "";

    /* JADX INFO: renamed from: j0 */
    public final nv0 f7951j0 = new nv0(this, 3);

    /* JADX WARN: Type inference failed for: r0v2, types: [lo1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [lo1] */
    public mo1() {
        final int i = 0;
        this.f7952k0 = new tt0(this) { // from class: lo1

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ mo1 f7373b;

            {
                this.f7373b = this;
            }

            @Override // p000.tt0
            public final Object invoke() {
                int i2 = i;
                fu2 fu2Var = fu2.f4218a;
                mo1 mo1Var = this.f7373b;
                switch (i2) {
                    case 0:
                        if (mo1Var.m3861v()) {
                            mo1Var.m5391Z();
                        }
                        break;
                    default:
                        if (mo1Var.m3861v()) {
                            mo1Var.m5390Y();
                        }
                        break;
                }
                return fu2Var;
            }
        };
        final int i2 = 1;
        this.f7953l0 = new tt0(this) { // from class: lo1

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ mo1 f7373b;

            {
                this.f7373b = this;
            }

            @Override // p000.tt0
            public final Object invoke() {
                int i3 = i2;
                fu2 fu2Var = fu2.f4218a;
                mo1 mo1Var = this.f7373b;
                switch (i3) {
                    case 0:
                        if (mo1Var.m3861v()) {
                            mo1Var.m5391Z();
                        }
                        break;
                    default:
                        if (mo1Var.m3861v()) {
                            mo1Var.m5390Y();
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
        final int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_mods, viewGroup, false);
        int i2 = R.id.btnClear;
        TextView textView = (TextView) zx0.m9291g(viewInflate, R.id.btnClear);
        if (textView != null) {
            i2 = R.id.btnEmptyRetry;
            MaterialButton materialButton = (MaterialButton) zx0.m9291g(viewInflate, R.id.btnEmptyRetry);
            if (materialButton != null) {
                i2 = R.id.emptyState;
                LinearLayout linearLayout = (LinearLayout) zx0.m9291g(viewInflate, R.id.emptyState);
                if (linearLayout != null) {
                    i2 = R.id.etSearch;
                    EditText editText = (EditText) zx0.m9291g(viewInflate, R.id.etSearch);
                    if (editText != null) {
                        i2 = R.id.ivProfile;
                        ImageView imageView = (ImageView) zx0.m9291g(viewInflate, R.id.ivProfile);
                        if (imageView != null) {
                            i2 = R.id.list;
                            RecyclerView recyclerView = (RecyclerView) zx0.m9291g(viewInflate, R.id.list);
                            if (recyclerView != null) {
                                i2 = R.id.profileBox;
                                FrameLayout frameLayout = (FrameLayout) zx0.m9291g(viewInflate, R.id.profileBox);
                                if (frameLayout != null) {
                                    i2 = R.id.starBadge;
                                    TextView textView2 = (TextView) zx0.m9291g(viewInflate, R.id.starBadge);
                                    if (textView2 != null) {
                                        i2 = R.id.swipe;
                                        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) zx0.m9291g(viewInflate, R.id.swipe);
                                        if (swipeRefreshLayout != null) {
                                            i2 = R.id.tvEmptyTitle;
                                            TextView textView3 = (TextView) zx0.m9291g(viewInflate, R.id.tvEmptyTitle);
                                            if (textView3 != null) {
                                                this.f7946e0 = new z10((LinearLayout) viewInflate, textView, materialButton, linearLayout, editText, imageView, recyclerView, frameLayout, textView2, swipeRefreshLayout, textView3);
                                                this.f7947f0 = new so1(this);
                                                z10 z10Var = this.f7946e0;
                                                z10Var.getClass();
                                                RecyclerView recyclerView2 = (RecyclerView) z10Var.f15208g;
                                                m3841R();
                                                final int i3 = 1;
                                                recyclerView2.setLayoutManager(new LinearLayoutManager(1));
                                                z10 z10Var2 = this.f7946e0;
                                                z10Var2.getClass();
                                                RecyclerView recyclerView3 = (RecyclerView) z10Var2.f15208g;
                                                so1 so1Var = this.f7947f0;
                                                if (so1Var == null) {
                                                    mb1.m5284A("adapter");
                                                    throw null;
                                                }
                                                recyclerView3.setAdapter(so1Var);
                                                z10 z10Var3 = this.f7946e0;
                                                z10Var3.getClass();
                                                ((SwipeRefreshLayout) z10Var3.f15211j).setColorSchemeResources(R.color.accent_button);
                                                z10 z10Var4 = this.f7946e0;
                                                z10Var4.getClass();
                                                ((SwipeRefreshLayout) z10Var4.f15211j).setProgressBackgroundColorSchemeResource(R.color.card_color);
                                                z10 z10Var5 = this.f7946e0;
                                                z10Var5.getClass();
                                                ((SwipeRefreshLayout) z10Var5.f15211j).setOnRefreshListener(new ij1(this, i3));
                                                z10 z10Var6 = this.f7946e0;
                                                z10Var6.getClass();
                                                final int i4 = 2;
                                                ((EditText) z10Var6.f15206e).addTextChangedListener(new xf0(this, i4));
                                                z10 z10Var7 = this.f7946e0;
                                                z10Var7.getClass();
                                                ((EditText) z10Var7.f15206e).setOnEditorActionListener(new jo1());
                                                z10 z10Var8 = this.f7946e0;
                                                z10Var8.getClass();
                                                ((TextView) z10Var8.f15203b).setOnClickListener(new View.OnClickListener(this) { // from class: ko1

                                                    /* JADX INFO: renamed from: b */
                                                    public final /* synthetic */ mo1 f6870b;

                                                    {
                                                        this.f6870b = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i5 = i;
                                                        mo1 mo1Var = this.f6870b;
                                                        switch (i5) {
                                                            case 0:
                                                                z10 z10Var9 = mo1Var.f7946e0;
                                                                z10Var9.getClass();
                                                                Editable text = ((EditText) z10Var9.f15206e).getText();
                                                                if (text != null) {
                                                                    text.clear();
                                                                }
                                                                break;
                                                            case 1:
                                                                mo1Var.m5389X(true);
                                                                break;
                                                            default:
                                                                ks0 ks0VarM3852m = mo1Var.m3852m();
                                                                MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                if (mainActivity != null) {
                                                                    mainActivity.m1487t(R.id.nav_settings, true);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                z10 z10Var9 = this.f7946e0;
                                                z10Var9.getClass();
                                                ((MaterialButton) z10Var9.f15204c).setOnClickListener(new View.OnClickListener(this) { // from class: ko1

                                                    /* JADX INFO: renamed from: b */
                                                    public final /* synthetic */ mo1 f6870b;

                                                    {
                                                        this.f6870b = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i5 = i3;
                                                        mo1 mo1Var = this.f6870b;
                                                        switch (i5) {
                                                            case 0:
                                                                z10 z10Var10 = mo1Var.f7946e0;
                                                                z10Var10.getClass();
                                                                Editable text = ((EditText) z10Var10.f15206e).getText();
                                                                if (text != null) {
                                                                    text.clear();
                                                                }
                                                                break;
                                                            case 1:
                                                                mo1Var.m5389X(true);
                                                                break;
                                                            default:
                                                                ks0 ks0VarM3852m = mo1Var.m3852m();
                                                                MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                if (mainActivity != null) {
                                                                    mainActivity.m1487t(R.id.nav_settings, true);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                z10 z10Var10 = this.f7946e0;
                                                z10Var10.getClass();
                                                ((FrameLayout) z10Var10.f15209h).setOnClickListener(new View.OnClickListener(this) { // from class: ko1

                                                    /* JADX INFO: renamed from: b */
                                                    public final /* synthetic */ mo1 f6870b;

                                                    {
                                                        this.f6870b = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i5 = i4;
                                                        mo1 mo1Var = this.f6870b;
                                                        switch (i5) {
                                                            case 0:
                                                                z10 z10Var11 = mo1Var.f7946e0;
                                                                z10Var11.getClass();
                                                                Editable text = ((EditText) z10Var11.f15206e).getText();
                                                                if (text != null) {
                                                                    text.clear();
                                                                }
                                                                break;
                                                            case 1:
                                                                mo1Var.m5389X(true);
                                                                break;
                                                            default:
                                                                ks0 ks0VarM3852m = mo1Var.m3852m();
                                                                MainActivity mainActivity = ks0VarM3852m instanceof MainActivity ? (MainActivity) ks0VarM3852m : null;
                                                                if (mainActivity != null) {
                                                                    mainActivity.m1487t(R.id.nav_settings, true);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                z10 z10Var11 = this.f7946e0;
                                                z10Var11.getClass();
                                                LinearLayout linearLayout2 = (LinearLayout) z10Var11.f15202a;
                                                linearLayout2.getClass();
                                                return linearLayout2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C0933v1.m7865l("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        return null;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: F */
    public final void mo986F() {
        this.f7946e0 = null;
        this.f5166L = true;
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: L */
    public final void mo990L() {
        this.f5166L = true;
        FirebaseAuth.getInstance().m1720d(this.f7951j0);
        h61.INSTANCE.getClass();
        h61.m3628b(this.f7952k0);
        x03.INSTANCE.getClass();
        x03.m8435c(this.f7953l0);
        C1015x9.INSTANCE.getClass();
        if (C1015x9.m8496d().isEmpty()) {
            m5389X(false);
        } else {
            m5388W();
        }
    }

    @Override // p000.hs0
    /* JADX INFO: renamed from: M */
    public final void mo991M() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        firebaseAuth.f2394c.remove(this.f7951j0);
        h61.INSTANCE.getClass();
        h61.m3637k(this.f7952k0);
        x03.INSTANCE.getClass();
        x03.m8440h(this.f7953l0);
        this.f5166L = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX INFO: renamed from: W */
    public final void m5388W() {
        ?? arrayList;
        z10 z10Var = this.f7946e0;
        if (z10Var == null) {
            return;
        }
        TextView textView = (TextView) z10Var.f15212k;
        MaterialButton materialButton = (MaterialButton) z10Var.f15204c;
        C1015x9.INSTANCE.getClass();
        List listM8496d = C1015x9.m8496d();
        if (this.f7948g0.length() == 0) {
            arrayList = listM8496d;
        } else {
            arrayList = new ArrayList();
            for (Object obj : listM8496d) {
                AppData appData = (AppData) obj;
                if (al2.m253H(appData.getName(), this.f7948g0, true) || al2.m253H(appData.getPackageName(), this.f7948g0, true)) {
                    arrayList.add(obj);
                }
            }
        }
        so1 so1Var = this.f7947f0;
        if (so1Var == null) {
            mb1.m5284A("adapter");
            throw null;
        }
        so1Var.m7338g(cy0.m2078g(arrayList, true));
        boolean z = arrayList.isEmpty() && !this.f7949h0;
        ((LinearLayout) z10Var.f15205d).setVisibility(z ? 0 : 8);
        if (z) {
            if (this.f7950i0 && listM8496d.isEmpty()) {
                textView.setText("Couldn't load games.\nCheck your connection.");
                materialButton.setVisibility(0);
            } else if (listM8496d.isEmpty()) {
                textView.setText("No games available yet.");
                materialButton.setVisibility(0);
            } else {
                textView.setText("No results for \"" + this.f7948g0 + "\"");
                materialButton.setVisibility(8);
            }
        }
        m5391Z();
    }

    /* JADX INFO: renamed from: X */
    public final void m5389X(boolean z) {
        if (this.f7949h0) {
            return;
        }
        this.f7949h0 = true;
        this.f7950i0 = false;
        z10 z10Var = this.f7946e0;
        if (z10Var != null) {
            ((SwipeRefreshLayout) z10Var.f15211j).setRefreshing(true);
        }
        C1015x9 c1015x9 = C1015x9.INSTANCE;
        C0782r c0782r = new C0782r(this, 11);
        c1015x9.getClass();
        C1015x9.m8498f(z, c0782r);
    }

    /* JADX INFO: renamed from: Y */
    public final void m5390Y() {
        z10 z10Var = this.f7946e0;
        if (z10Var == null) {
            return;
        }
        va3 va3VarM1721e = FirebaseAuth.getInstance().m1721e();
        int i = 8;
        ((FrameLayout) z10Var.f15209h).setVisibility(va3VarM1721e != null ? 0 : 8);
        TextView textView = (TextView) z10Var.f15210i;
        if (va3VarM1721e != null) {
            x03 x03Var = x03.INSTANCE;
            Context contextM3841R = m3841R();
            x03Var.getClass();
            if (x03.m8442j(contextM3841R) == w03.ACTIVE) {
                i = 0;
            }
        }
        textView.setVisibility(i);
        if (va3VarM1721e != null) {
            z72 z72VarM108c = ComponentCallbacks2C0115a.m1490b(m3854o()).m108c(this);
            Uri uriM7962c = va3VarM1721e.m7962c();
            t72 t72VarM9080l = z72VarM108c.m9080l(Drawable.class);
            t72 t72VarM7448E = t72VarM9080l.m7448E(uriM7962c);
            if (uriM7962c != null && "android.resource".equals(uriM7962c.getScheme())) {
                t72VarM7448E = t72VarM9080l.m7453y(t72VarM7448E);
            }
            t72VarM7448E.getClass();
            gc0 gc0Var = gc0.f4434b;
            ((t72) ((t72) ((t72) t72VarM7448E.m9180r(new C0320ep())).m9172j(R.color.card_color)).m9168e(R.mipmap.ic_launcher_round)).m7446C((ImageView) z10Var.f15207f);
        }
        m5391Z();
    }

    /* JADX INFO: renamed from: Z */
    public final void m5391Z() {
        if (this.f7946e0 == null) {
            return;
        }
        so1 so1Var = this.f7947f0;
        if (so1Var == null) {
            mb1.m5284A("adapter");
            throw null;
        }
        so1Var.f12078e = FirebaseAuth.getInstance().m1721e() != null;
        so1Var.f11826a.m7419c(0, "state", so1Var.mo3434a());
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
