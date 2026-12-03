package p000;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.aadil.virtual.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ht0 {

    /* JADX INFO: renamed from: a */
    public final te0 f5216a;

    /* JADX INFO: renamed from: b */
    public final if2 f5217b;

    /* JADX INFO: renamed from: c */
    public final hs0 f5218c;

    /* JADX INFO: renamed from: d */
    public boolean f5219d = false;

    /* JADX INFO: renamed from: e */
    public int f5220e = -1;

    public ht0(te0 te0Var, if2 if2Var, ClassLoader classLoader, vs0 vs0Var, Bundle bundle) {
        this.f5216a = te0Var;
        this.f5217b = if2Var;
        gt0 gt0Var = (gt0) bundle.getParcelable("state");
        hs0 hs0VarM8039a = vs0Var.m8039a(gt0Var.f4675a);
        hs0VarM8039a.f5189f = gt0Var.f4676b;
        hs0VarM8039a.f5197t = gt0Var.f4677c;
        hs0VarM8039a.f5199v = true;
        hs0VarM8039a.f5157C = gt0Var.f4678d;
        hs0VarM8039a.f5158D = gt0Var.f4679e;
        hs0VarM8039a.f5159E = gt0Var.f4680f;
        hs0VarM8039a.f5162H = gt0Var.f4681m;
        hs0VarM8039a.f5196s = gt0Var.f4682n;
        hs0VarM8039a.f5161G = gt0Var.f4683o;
        hs0VarM8039a.f5160F = gt0Var.f4684p;
        hs0VarM8039a.f5176V = wb1.values()[gt0Var.f4685q];
        hs0VarM8039a.f5192o = gt0Var.f4686r;
        hs0VarM8039a.f5193p = gt0Var.f4687s;
        hs0VarM8039a.f5170P = gt0Var.f4688t;
        this.f5218c = hs0VarM8039a;
        hs0VarM8039a.f5183b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        hs0VarM8039a.m3844U(bundle2);
        if (at0.m668F(2)) {
            Objects.toString(hs0VarM8039a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3865a() {
        boolean zM668F = at0.m668F(3);
        hs0 hs0Var = this.f5218c;
        if (zM668F) {
            Objects.toString(hs0Var);
        }
        Bundle bundle = hs0Var.f5183b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        hs0Var.f5155A.m680M();
        hs0Var.f5181a = 3;
        hs0Var.f5166L = false;
        hs0Var.mo996z();
        if (!hs0Var.f5166L) {
            throw new sm2(hl0.m3741f("Fragment ", hs0Var, " did not call through to super.onActivityCreated()"));
        }
        if (at0.m668F(3)) {
            hs0Var.toString();
        }
        if (hs0Var.f5168N != null) {
            Bundle bundle2 = hs0Var.f5183b;
            Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
            SparseArray<Parcelable> sparseArray = hs0Var.f5185c;
            if (sparseArray != null) {
                hs0Var.f5168N.restoreHierarchyState(sparseArray);
                hs0Var.f5185c = null;
            }
            hs0Var.f5166L = false;
            hs0Var.mo992N(bundle3);
            if (!hs0Var.f5166L) {
                throw new sm2(hl0.m3741f("Fragment ", hs0Var, " did not call through to super.onViewStateRestored()"));
            }
            if (hs0Var.f5168N != null) {
                hs0Var.f5178X.m5458a(vb1.ON_CREATE);
            }
        }
        hs0Var.f5183b = null;
        at0 at0Var = hs0Var.f5155A;
        at0Var.f970E = false;
        at0Var.f971F = false;
        at0Var.f977L.f3172g = false;
        at0Var.m715t(4);
        this.f5216a.m7516i(false);
    }

    /* JADX INFO: renamed from: b */
    public final void m3866b() {
        hs0 hs0Var;
        View view;
        View view2;
        hs0 hs0Var2 = this.f5218c;
        View view3 = hs0Var2.f5167M;
        while (true) {
            hs0Var = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            hs0 hs0Var3 = tag instanceof hs0 ? (hs0) tag : null;
            if (hs0Var3 != null) {
                hs0Var = hs0Var3;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        hs0 hs0Var4 = hs0Var2.f5156B;
        if (hs0Var != null && hs0Var != hs0Var4) {
            int i = hs0Var2.f5158D;
            it0 it0Var = jt0.f6404a;
            StringBuilder sb = new StringBuilder("Attempting to nest fragment ");
            sb.append(hs0Var2);
            sb.append(" within the view of parent fragment ");
            sb.append(hs0Var);
            sb.append(" via container with ID ");
            jt0.m4584b(new ft0(hs0Var2, li2.m5070k(sb, i, " without using parent's childFragmentManager")));
            jt0.m4583a(hs0Var2).getClass();
        }
        ArrayList arrayList = (ArrayList) this.f5217b.f5506b;
        ViewGroup viewGroup = hs0Var2.f5167M;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = arrayList.indexOf(hs0Var2);
            for (int i2 = iIndexOf - 1; i2 >= 0; i2--) {
                hs0 hs0Var5 = (hs0) arrayList.get(i2);
                if (hs0Var5.f5167M == viewGroup && (view2 = hs0Var5.f5168N) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= arrayList.size()) {
                    break;
                }
                hs0 hs0Var6 = (hs0) arrayList.get(iIndexOf);
                if (hs0Var6.f5167M == viewGroup && (view = hs0Var6.f5168N) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        hs0Var2.f5167M.addView(hs0Var2.f5168N, iIndexOfChild);
    }

    /* JADX INFO: renamed from: c */
    public final void m3867c() {
        boolean zM668F = at0.m668F(3);
        hs0 hs0Var = this.f5218c;
        if (zM668F) {
            Objects.toString(hs0Var);
        }
        hs0 hs0Var2 = hs0Var.f5191n;
        ht0 ht0Var = null;
        if2 if2Var = this.f5217b;
        if (hs0Var2 != null) {
            ht0 ht0Var2 = (ht0) ((HashMap) if2Var.f5507c).get(hs0Var2.f5189f);
            if (ht0Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(hs0Var);
                hs0 hs0Var3 = hs0Var.f5191n;
                sb.append(" declared target fragment ");
                sb.append(hs0Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            hs0Var.f5192o = hs0Var.f5191n.f5189f;
            hs0Var.f5191n = null;
            ht0Var = ht0Var2;
        } else {
            String str = hs0Var.f5192o;
            if (str != null && (ht0Var = (ht0) ((HashMap) if2Var.f5507c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(hs0Var);
                sb2.append(" declared target fragment ");
                C0933v1.m7860g(li2.m5071l(sb2, hs0Var.f5192o, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (ht0Var != null) {
            ht0Var.m3875k();
        }
        at0 at0Var = hs0Var.f5202y;
        hs0Var.f5203z = at0Var.f998t;
        hs0Var.f5156B = at0Var.f1000v;
        te0 te0Var = this.f5216a;
        te0Var.m7522q(false);
        ArrayList arrayList = hs0Var.f5184b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gs0) obj).mo1879a();
        }
        arrayList.clear();
        hs0Var.f5155A.m696b(hs0Var.f5203z, hs0Var.mo995j(), hs0Var);
        hs0Var.f5181a = 0;
        hs0Var.f5166L = false;
        hs0Var.mo984B(hs0Var.f5203z.f6390n);
        if (!hs0Var.f5166L) {
            throw new sm2(hl0.m3741f("Fragment ", hs0Var, " did not call through to super.onAttach()"));
        }
        Iterator it = hs0Var.f5202y.f991m.iterator();
        while (it.hasNext()) {
            ((et0) it.next()).mo2815a();
        }
        at0 at0Var2 = hs0Var.f5155A;
        at0Var2.f970E = false;
        at0Var2.f971F = false;
        at0Var2.f977L.f3172g = false;
        at0Var2.m715t(0);
        te0Var.m7517l(false);
    }

    /* JADX INFO: renamed from: d */
    public final int m3868d() {
        Object obj;
        hs0 hs0Var = this.f5218c;
        if (hs0Var.f5202y == null) {
            return hs0Var.f5181a;
        }
        int iMin = this.f5220e;
        int iOrdinal = hs0Var.f5176V.ordinal();
        int i = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (hs0Var.f5197t) {
            boolean z = hs0Var.f5198u;
            int i2 = this.f5220e;
            if (z) {
                iMin = Math.max(i2, 2);
                View view = hs0Var.f5168N;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = i2 < 4 ? Math.min(iMin, hs0Var.f5181a) : Math.min(iMin, 1);
            }
        }
        if (!hs0Var.f5195r) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = hs0Var.f5167M;
        if (viewGroup != null) {
            z50 z50VarM9069f = z50.m9069f(viewGroup, hs0Var.m3857r());
            ui2 ui2VarM9073d = z50VarM9069f.m9073d(hs0Var);
            int i3 = ui2VarM9073d != null ? ui2VarM9073d.f12813b : 0;
            ArrayList arrayList = z50VarM9069f.f15254c;
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i4);
                i4++;
                ui2 ui2Var = (ui2) obj;
                if (mb1.m5298b(ui2Var.f12814c, hs0Var) && !ui2Var.f12817f) {
                    break;
                }
            }
            ui2 ui2Var2 = (ui2) obj;
            i = ui2Var2 != null ? ui2Var2.f12813b : 0;
            int i5 = i3 == 0 ? -1 : vi2.f13395a[li2.m5079t(i3)];
            if (i5 != -1 && i5 != 1) {
                i = i3;
            }
        }
        if (i == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i == 3) {
            iMin = Math.max(iMin, 3);
        } else if (hs0Var.f5196s) {
            iMin = hs0Var.m3863x() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (hs0Var.f5169O && hs0Var.f5181a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (at0.m668F(2)) {
            Objects.toString(hs0Var);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: e */
    public final void m3869e() {
        Bundle bundle;
        int i = 3;
        boolean zM668F = at0.m668F(3);
        hs0 hs0Var = this.f5218c;
        if (zM668F) {
            Objects.toString(hs0Var);
        }
        Bundle bundle2 = hs0Var.f5183b;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
        if (hs0Var.f5174T) {
            hs0Var.f5181a = 1;
            Bundle bundle4 = hs0Var.f5183b;
            if (bundle4 == null || (bundle = bundle4.getBundle("childFragmentManager")) == null) {
                return;
            }
            hs0Var.f5155A.m686S(bundle);
            at0 at0Var = hs0Var.f5155A;
            at0Var.f970E = false;
            at0Var.f971F = false;
            at0Var.f977L.f3172g = false;
            at0Var.m715t(1);
            return;
        }
        te0 te0Var = this.f5216a;
        te0Var.m7523r(false);
        hs0Var.f5155A.m680M();
        hs0Var.f5181a = 1;
        hs0Var.f5166L = false;
        hs0Var.f5177W.m4445a(new o42(hs0Var, i));
        hs0Var.mo985C(bundle3);
        hs0Var.f5174T = true;
        if (!hs0Var.f5166L) {
            throw new sm2(hl0.m3741f("Fragment ", hs0Var, " did not call through to super.onCreate()"));
        }
        hs0Var.f5177W.m4448d(vb1.ON_CREATE);
        te0Var.m7518m(false);
    }

    /* JADX INFO: renamed from: f */
    public final void m3870f() {
        String resourceName;
        hs0 hs0Var = this.f5218c;
        if (hs0Var.f5197t) {
            return;
        }
        if (at0.m668F(3)) {
            Objects.toString(hs0Var);
        }
        Bundle bundle = hs0Var.f5183b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterMo988H = hs0Var.mo988H(bundle2);
        hs0Var.f5173S = layoutInflaterMo988H;
        ViewGroup viewGroup2 = hs0Var.f5167M;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = hs0Var.f5158D;
            if (i != 0) {
                if (i == -1) {
                    pt1.m6581o(hl0.m3741f("Cannot create fragment ", hs0Var, " for a container view with no id"));
                    return;
                }
                viewGroup = (ViewGroup) hs0Var.f5202y.f999u.mo115z(i);
                if (viewGroup == null) {
                    if (!hs0Var.f5199v) {
                        try {
                            resourceName = hs0Var.m3841R().getResources().getResourceName(hs0Var.f5158D);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(hs0Var.f5158D) + " (" + resourceName + ") for fragment " + hs0Var);
                    }
                } else if (!(viewGroup instanceof ms0)) {
                    it0 it0Var = jt0.f6404a;
                    jt0.m4584b(new ft0(hs0Var, "Attempting to add fragment " + hs0Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    jt0.m4583a(hs0Var).getClass();
                }
            }
        }
        hs0Var.f5167M = viewGroup;
        hs0Var.mo993O(layoutInflaterMo988H, viewGroup, bundle2);
        if (hs0Var.f5168N != null) {
            if (at0.m668F(3)) {
                Objects.toString(hs0Var);
            }
            hs0Var.f5168N.setSaveFromParentEnabled(false);
            hs0Var.f5168N.setTag(R.id.fragment_container_view_tag, hs0Var);
            if (viewGroup != null) {
                m3866b();
            }
            if (hs0Var.f5160F) {
                hs0Var.f5168N.setVisibility(8);
            }
            View view = hs0Var.f5168N;
            WeakHashMap weakHashMap = fz2.f4305a;
            boolean zIsAttachedToWindow = view.isAttachedToWindow();
            View view2 = hs0Var.f5168N;
            if (zIsAttachedToWindow) {
                view2.requestApplyInsets();
            } else {
                view2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0880tm(view2, 2));
            }
            Bundle bundle3 = hs0Var.f5183b;
            if (bundle3 != null) {
                bundle3.getBundle("savedInstanceState");
            }
            hs0Var.f5155A.m715t(2);
            this.f5216a.m7528x(false);
            int visibility = hs0Var.f5168N.getVisibility();
            hs0Var.m3851l().f4199j = hs0Var.f5168N.getAlpha();
            if (hs0Var.f5167M != null && visibility == 0) {
                View viewFindFocus = hs0Var.f5168N.findFocus();
                if (viewFindFocus != null) {
                    hs0Var.m3851l().f4200k = viewFindFocus;
                    if (at0.m668F(2)) {
                        viewFindFocus.toString();
                        Objects.toString(hs0Var);
                    }
                }
                hs0Var.f5168N.setAlpha(0.0f);
            }
        }
        hs0Var.f5181a = 2;
    }

    /* JADX INFO: renamed from: g */
    public final void m3871g() throws Exception {
        hs0 hs0VarM4085y;
        boolean zM668F = at0.m668F(3);
        hs0 hs0Var = this.f5218c;
        if (zM668F) {
            Objects.toString(hs0Var);
        }
        boolean zIsChangingConfigurations = true;
        int i = 0;
        boolean z = hs0Var.f5196s && !hs0Var.m3863x();
        if2 if2Var = this.f5217b;
        if (z) {
            if2Var.m4073m0(hs0Var.f5189f, null);
        }
        if (!z) {
            dt0 dt0Var = (dt0) if2Var.f5509e;
            if (!((dt0Var.f3167b.containsKey(hs0Var.f5189f) && dt0Var.f3170e) ? dt0Var.f3171f : true)) {
                String str = hs0Var.f5192o;
                if (str != null && (hs0VarM4085y = if2Var.m4085y(str)) != null && hs0VarM4085y.f5162H) {
                    hs0Var.f5191n = hs0VarM4085y;
                }
                hs0Var.f5181a = 0;
                return;
            }
        }
        js0 js0Var = hs0Var.f5203z;
        if (js0Var != null) {
            zIsChangingConfigurations = ((dt0) if2Var.f5509e).f3171f;
        } else {
            ks0 ks0Var = js0Var.f6390n;
            if (ks0Var != null) {
                zIsChangingConfigurations = true ^ ks0Var.isChangingConfigurations();
            }
        }
        if (z || zIsChangingConfigurations) {
            dt0 dt0Var2 = (dt0) if2Var.f5509e;
            dt0Var2.getClass();
            if (at0.m668F(3)) {
                Objects.toString(hs0Var);
            }
            dt0Var2.m2389d(hs0Var.f5189f);
        }
        hs0Var.f5155A.m706k();
        hs0Var.f5177W.m4448d(vb1.ON_DESTROY);
        hs0Var.f5181a = 0;
        hs0Var.f5166L = false;
        hs0Var.f5174T = false;
        hs0Var.mo3838E();
        if (!hs0Var.f5166L) {
            throw new sm2(hl0.m3741f("Fragment ", hs0Var, " did not call through to super.onDestroy()"));
        }
        this.f5216a.m7519n(false);
        ArrayList arrayListM4030C = if2Var.m4030C();
        int size = arrayListM4030C.size();
        while (i < size) {
            Object obj = arrayListM4030C.get(i);
            i++;
            ht0 ht0Var = (ht0) obj;
            if (ht0Var != null) {
                hs0 hs0Var2 = ht0Var.f5218c;
                if (hs0Var.f5189f.equals(hs0Var2.f5192o)) {
                    hs0Var2.f5191n = hs0Var;
                    hs0Var2.f5192o = null;
                }
            }
        }
        String str2 = hs0Var.f5192o;
        if (str2 != null) {
            hs0Var.f5191n = if2Var.m4085y(str2);
        }
        if2Var.m4048X(this);
    }

    /* JADX INFO: renamed from: h */
    public final void m3872h() {
        View view;
        boolean zM668F = at0.m668F(3);
        hs0 hs0Var = this.f5218c;
        if (zM668F) {
            Objects.toString(hs0Var);
        }
        ViewGroup viewGroup = hs0Var.f5167M;
        if (viewGroup != null && (view = hs0Var.f5168N) != null) {
            viewGroup.removeView(view);
        }
        hs0Var.f5155A.m715t(1);
        if (hs0Var.f5168N != null) {
            mt0 mt0Var = hs0Var.f5178X;
            mt0Var.m5459c();
            if (mt0Var.f8017d.f6123c.compareTo(wb1.f13810c) >= 0) {
                hs0Var.f5178X.m5458a(vb1.ON_DESTROY);
            }
        }
        hs0Var.f5181a = 1;
        hs0Var.f5166L = false;
        hs0Var.mo986F();
        if (!hs0Var.f5166L) {
            throw new sm2(hl0.m3741f("Fragment ", hs0Var, " did not call through to super.onDestroyView()"));
        }
        si2 si2Var = ((ze1) new my0(hs0Var.mo3848g(), ze1.f15418d).m5502u(ze1.class)).f15419b;
        int i = si2Var.f11977c;
        for (int i2 = 0; i2 < i; i2++) {
            ((ye1) si2Var.f11976b[i2]).m8822i();
        }
        hs0Var.f5200w = false;
        this.f5216a.m7529y(false);
        hs0Var.f5167M = null;
        hs0Var.f5168N = null;
        hs0Var.f5178X = null;
        hs0Var.f5179Y.m5122h(null);
        hs0Var.f5198u = false;
    }

    /* JADX INFO: renamed from: i */
    public final void m3873i() throws Exception {
        boolean zM668F = at0.m668F(3);
        hs0 hs0Var = this.f5218c;
        if (zM668F) {
            Objects.toString(hs0Var);
        }
        hs0Var.f5181a = -1;
        hs0Var.f5166L = false;
        hs0Var.mo987G();
        hs0Var.f5173S = null;
        if (!hs0Var.f5166L) {
            throw new sm2(hl0.m3741f("Fragment ", hs0Var, " did not call through to super.onDetach()"));
        }
        at0 at0Var = hs0Var.f5155A;
        if (!at0Var.f972G) {
            at0Var.m706k();
            hs0Var.f5155A = new at0();
        }
        this.f5216a.m7520o(false);
        hs0Var.f5181a = -1;
        hs0Var.f5203z = null;
        hs0Var.f5156B = null;
        hs0Var.f5202y = null;
        if (!hs0Var.f5196s || hs0Var.m3863x()) {
            dt0 dt0Var = (dt0) this.f5217b.f5509e;
            if (!((dt0Var.f3167b.containsKey(hs0Var.f5189f) && dt0Var.f3170e) ? dt0Var.f3171f : true)) {
                return;
            }
        }
        if (at0.m668F(3)) {
            Objects.toString(hs0Var);
        }
        hs0Var.m3860u();
    }

    /* JADX INFO: renamed from: j */
    public final void m3874j() {
        hs0 hs0Var = this.f5218c;
        if (hs0Var.f5197t && hs0Var.f5198u && !hs0Var.f5200w) {
            if (at0.m668F(3)) {
                Objects.toString(hs0Var);
            }
            Bundle bundle = hs0Var.f5183b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            LayoutInflater layoutInflaterMo988H = hs0Var.mo988H(bundle2);
            hs0Var.f5173S = layoutInflaterMo988H;
            hs0Var.mo993O(layoutInflaterMo988H, null, bundle2);
            View view = hs0Var.f5168N;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                hs0Var.f5168N.setTag(R.id.fragment_container_view_tag, hs0Var);
                if (hs0Var.f5160F) {
                    hs0Var.f5168N.setVisibility(8);
                }
                Bundle bundle3 = hs0Var.f5183b;
                if (bundle3 != null) {
                    bundle3.getBundle("savedInstanceState");
                }
                hs0Var.f5155A.m715t(2);
                this.f5216a.m7528x(false);
                hs0Var.f5181a = 2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m3875k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if2 if2Var = this.f5217b;
        boolean z = this.f5219d;
        hs0 hs0Var = this.f5218c;
        if (z) {
            if (at0.m668F(2)) {
                Objects.toString(hs0Var);
                return;
            }
            return;
        }
        try {
            this.f5219d = true;
            boolean z2 = false;
            while (true) {
                int iM3868d = m3868d();
                int i = hs0Var.f5181a;
                int i2 = 3;
                if (iM3868d == i) {
                    if (!z2 && i == -1 && hs0Var.f5196s && !hs0Var.m3863x()) {
                        if (at0.m668F(3)) {
                            Objects.toString(hs0Var);
                        }
                        dt0 dt0Var = (dt0) if2Var.f5509e;
                        dt0Var.getClass();
                        if (at0.m668F(3)) {
                            Objects.toString(hs0Var);
                        }
                        dt0Var.m2389d(hs0Var.f5189f);
                        if2Var.m4048X(this);
                        if (at0.m668F(3)) {
                            Objects.toString(hs0Var);
                        }
                        hs0Var.m3860u();
                    }
                    if (hs0Var.f5172R) {
                        if (hs0Var.f5168N != null && (viewGroup = hs0Var.f5167M) != null) {
                            z50 z50VarM9069f = z50.m9069f(viewGroup, hs0Var.m3857r());
                            if (hs0Var.f5160F) {
                                if (at0.m668F(2)) {
                                    Objects.toString(hs0Var);
                                }
                                z50VarM9069f.m9070a(3, 1, this);
                            } else {
                                if (at0.m668F(2)) {
                                    Objects.toString(hs0Var);
                                }
                                z50VarM9069f.m9070a(2, 1, this);
                            }
                        }
                        at0 at0Var = hs0Var.f5202y;
                        if (at0Var != null && hs0Var.f5195r && at0.m669G(hs0Var)) {
                            at0Var.f969D = true;
                        }
                        hs0Var.f5172R = false;
                        hs0Var.f5155A.m709n();
                    }
                    this.f5219d = false;
                    return;
                }
                if (iM3868d <= i) {
                    switch (i - 1) {
                        case -1:
                            m3873i();
                            break;
                        case 0:
                            m3871g();
                            break;
                        case 1:
                            m3872h();
                            hs0Var.f5181a = 1;
                            break;
                        case 2:
                            hs0Var.f5198u = false;
                            hs0Var.f5181a = 2;
                            break;
                        case 3:
                            if (at0.m668F(3)) {
                                Objects.toString(hs0Var);
                            }
                            if (hs0Var.f5168N != null && hs0Var.f5185c == null) {
                                m3879o();
                            }
                            if (hs0Var.f5168N != null && (viewGroup2 = hs0Var.f5167M) != null) {
                                z50 z50VarM9069f2 = z50.m9069f(viewGroup2, hs0Var.m3857r());
                                if (at0.m668F(2)) {
                                    Objects.toString(hs0Var);
                                }
                                z50VarM9069f2.m9070a(1, 3, this);
                            }
                            hs0Var.f5181a = 3;
                            break;
                        case 4:
                            m3881q();
                            break;
                        case 5:
                            hs0Var.f5181a = 5;
                            break;
                        case 6:
                            m3876l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            m3867c();
                            break;
                        case 1:
                            m3869e();
                            break;
                        case 2:
                            m3874j();
                            m3870f();
                            break;
                        case 3:
                            m3865a();
                            break;
                        case 4:
                            if (hs0Var.f5168N != null && (viewGroup3 = hs0Var.f5167M) != null) {
                                z50 z50VarM9069f3 = z50.m9069f(viewGroup3, hs0Var.m3857r());
                                int visibility = hs0Var.f5168N.getVisibility();
                                if (visibility == 0) {
                                    i2 = 2;
                                } else if (visibility == 4) {
                                    i2 = 4;
                                } else if (visibility != 8) {
                                    throw new IllegalArgumentException("Unknown visibility " + visibility);
                                }
                                if (at0.m668F(2)) {
                                    Objects.toString(hs0Var);
                                }
                                z50VarM9069f3.m9070a(i2, 2, this);
                            }
                            hs0Var.f5181a = 4;
                            break;
                        case 5:
                            m3880p();
                            break;
                        case 6:
                            hs0Var.f5181a = 6;
                            break;
                        case 7:
                            m3878n();
                            break;
                    }
                }
                z2 = true;
            }
        } catch (Throwable th) {
            this.f5219d = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m3876l() {
        boolean zM668F = at0.m668F(3);
        hs0 hs0Var = this.f5218c;
        if (zM668F) {
            Objects.toString(hs0Var);
        }
        hs0Var.f5155A.m715t(5);
        if (hs0Var.f5168N != null) {
            hs0Var.f5178X.m5458a(vb1.ON_PAUSE);
        }
        hs0Var.f5177W.m4448d(vb1.ON_PAUSE);
        hs0Var.f5181a = 6;
        hs0Var.f5166L = false;
        hs0Var.mo2100I();
        if (!hs0Var.f5166L) {
            throw new sm2(hl0.m3741f("Fragment ", hs0Var, " did not call through to super.onPause()"));
        }
        this.f5216a.m7521p(false);
    }

    /* JADX INFO: renamed from: m */
    public final void m3877m(ClassLoader classLoader) {
        hs0 hs0Var = this.f5218c;
        Bundle bundle = hs0Var.f5183b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (hs0Var.f5183b.getBundle("savedInstanceState") == null) {
            hs0Var.f5183b.putBundle("savedInstanceState", new Bundle());
        }
        hs0Var.f5185c = hs0Var.f5183b.getSparseParcelableArray("viewState");
        hs0Var.f5187d = hs0Var.f5183b.getBundle("viewRegistryState");
        gt0 gt0Var = (gt0) hs0Var.f5183b.getParcelable("state");
        if (gt0Var != null) {
            hs0Var.f5192o = gt0Var.f4686r;
            hs0Var.f5193p = gt0Var.f4687s;
            Boolean bool = hs0Var.f5188e;
            if (bool != null) {
                hs0Var.f5170P = bool.booleanValue();
                hs0Var.f5188e = null;
            } else {
                hs0Var.f5170P = gt0Var.f4688t;
            }
        }
        if (hs0Var.f5170P) {
            return;
        }
        hs0Var.f5169O = true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    /* JADX INFO: renamed from: n */
    public final void m3878n() {
        boolean zM668F = at0.m668F(3);
        hs0 hs0Var = this.f5218c;
        if (zM668F) {
            Objects.toString(hs0Var);
        }
        fs0 fs0Var = hs0Var.f5171Q;
        View view = fs0Var == null ? null : fs0Var.f4200k;
        if (view != null) {
            if (view == hs0Var.f5168N) {
                view.requestFocus();
                if (at0.m668F(2)) {
                    view.toString();
                    Objects.toString(hs0Var);
                    Objects.toString(hs0Var.f5168N.findFocus());
                }
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == hs0Var.f5168N) {
                            view.requestFocus();
                            if (at0.m668F(2)) {
                                view.toString();
                                Objects.toString(hs0Var);
                                Objects.toString(hs0Var.f5168N.findFocus());
                            }
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
            }
        }
        hs0Var.m3851l().f4200k = null;
        hs0Var.f5155A.m680M();
        hs0Var.f5155A.m720y(true);
        hs0Var.f5181a = 7;
        hs0Var.f5166L = false;
        hs0Var.mo2101J();
        if (!hs0Var.f5166L) {
            throw new sm2(hl0.m3741f("Fragment ", hs0Var, " did not call through to super.onResume()"));
        }
        jc1 jc1Var = hs0Var.f5177W;
        vb1 vb1Var = vb1.ON_RESUME;
        jc1Var.m4448d(vb1Var);
        if (hs0Var.f5168N != null) {
            hs0Var.f5178X.f8017d.m4448d(vb1Var);
        }
        at0 at0Var = hs0Var.f5155A;
        at0Var.f970E = false;
        at0Var.f971F = false;
        at0Var.f977L.f3172g = false;
        at0Var.m715t(7);
        this.f5216a.m7524s(false);
        this.f5217b.m4073m0(hs0Var.f5189f, null);
        hs0Var.f5183b = null;
        hs0Var.f5185c = null;
        hs0Var.f5187d = null;
    }

    /* JADX INFO: renamed from: o */
    public final void m3879o() {
        hs0 hs0Var = this.f5218c;
        if (hs0Var.f5168N == null) {
            return;
        }
        if (at0.m668F(2)) {
            Objects.toString(hs0Var);
            Objects.toString(hs0Var.f5168N);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        hs0Var.f5168N.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            hs0Var.f5185c = sparseArray;
        }
        Bundle bundle = new Bundle();
        hs0Var.f5178X.f8018e.m2823G(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        hs0Var.f5187d = bundle;
    }

    /* JADX INFO: renamed from: p */
    public final void m3880p() {
        boolean zM668F = at0.m668F(3);
        hs0 hs0Var = this.f5218c;
        if (zM668F) {
            Objects.toString(hs0Var);
        }
        hs0Var.f5155A.m680M();
        hs0Var.f5155A.m720y(true);
        hs0Var.f5181a = 5;
        hs0Var.f5166L = false;
        hs0Var.mo990L();
        if (!hs0Var.f5166L) {
            throw new sm2(hl0.m3741f("Fragment ", hs0Var, " did not call through to super.onStart()"));
        }
        jc1 jc1Var = hs0Var.f5177W;
        vb1 vb1Var = vb1.ON_START;
        jc1Var.m4448d(vb1Var);
        if (hs0Var.f5168N != null) {
            hs0Var.f5178X.f8017d.m4448d(vb1Var);
        }
        at0 at0Var = hs0Var.f5155A;
        at0Var.f970E = false;
        at0Var.f971F = false;
        at0Var.f977L.f3172g = false;
        at0Var.m715t(5);
        this.f5216a.m7526v(false);
    }

    /* JADX INFO: renamed from: q */
    public final void m3881q() {
        boolean zM668F = at0.m668F(3);
        hs0 hs0Var = this.f5218c;
        if (zM668F) {
            Objects.toString(hs0Var);
        }
        at0 at0Var = hs0Var.f5155A;
        at0Var.f971F = true;
        at0Var.f977L.f3172g = true;
        at0Var.m715t(4);
        if (hs0Var.f5168N != null) {
            hs0Var.f5178X.m5458a(vb1.ON_STOP);
        }
        hs0Var.f5177W.m4448d(vb1.ON_STOP);
        hs0Var.f5181a = 4;
        hs0Var.f5166L = false;
        hs0Var.mo991M();
        if (!hs0Var.f5166L) {
            throw new sm2(hl0.m3741f("Fragment ", hs0Var, " did not call through to super.onStop()"));
        }
        this.f5216a.m7527w(false);
    }

    public ht0(te0 te0Var, if2 if2Var, hs0 hs0Var) {
        this.f5216a = te0Var;
        this.f5217b = if2Var;
        this.f5218c = hs0Var;
    }

    public ht0(te0 te0Var, if2 if2Var, hs0 hs0Var, Bundle bundle) {
        this.f5216a = te0Var;
        this.f5217b = if2Var;
        this.f5218c = hs0Var;
        hs0Var.f5185c = null;
        hs0Var.f5187d = null;
        hs0Var.f5201x = 0;
        hs0Var.f5198u = false;
        hs0Var.f5195r = false;
        hs0 hs0Var2 = hs0Var.f5191n;
        hs0Var.f5192o = hs0Var2 != null ? hs0Var2.f5189f : null;
        hs0Var.f5191n = null;
        hs0Var.f5183b = bundle;
        hs0Var.f5190m = bundle.getBundle("arguments");
    }
}
