package p000;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aadil.virtual.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class hs0 implements ComponentCallbacks, View.OnCreateContextMenuListener, hc1, tz2, m11, rc2 {

    /* JADX INFO: renamed from: d0 */
    public static final Object f5154d0 = new Object();

    /* JADX INFO: renamed from: B */
    public hs0 f5156B;

    /* JADX INFO: renamed from: C */
    public int f5157C;

    /* JADX INFO: renamed from: D */
    public int f5158D;

    /* JADX INFO: renamed from: E */
    public String f5159E;

    /* JADX INFO: renamed from: F */
    public boolean f5160F;

    /* JADX INFO: renamed from: G */
    public boolean f5161G;

    /* JADX INFO: renamed from: H */
    public boolean f5162H;

    /* JADX INFO: renamed from: I */
    public boolean f5163I;

    /* JADX INFO: renamed from: J */
    public boolean f5164J;

    /* JADX INFO: renamed from: L */
    public boolean f5166L;

    /* JADX INFO: renamed from: M */
    public ViewGroup f5167M;

    /* JADX INFO: renamed from: N */
    public View f5168N;

    /* JADX INFO: renamed from: O */
    public boolean f5169O;

    /* JADX INFO: renamed from: Q */
    public fs0 f5171Q;

    /* JADX INFO: renamed from: R */
    public boolean f5172R;

    /* JADX INFO: renamed from: S */
    public LayoutInflater f5173S;

    /* JADX INFO: renamed from: T */
    public boolean f5174T;

    /* JADX INFO: renamed from: U */
    public String f5175U;

    /* JADX INFO: renamed from: V */
    public wb1 f5176V;

    /* JADX INFO: renamed from: W */
    public jc1 f5177W;

    /* JADX INFO: renamed from: X */
    public mt0 f5178X;

    /* JADX INFO: renamed from: Y */
    public final lp1 f5179Y;

    /* JADX INFO: renamed from: Z */
    public ev1 f5180Z;

    /* JADX INFO: renamed from: a0 */
    public final AtomicInteger f5182a0;

    /* JADX INFO: renamed from: b */
    public Bundle f5183b;

    /* JADX INFO: renamed from: b0 */
    public final ArrayList f5184b0;

    /* JADX INFO: renamed from: c */
    public SparseArray f5185c;

    /* JADX INFO: renamed from: c0 */
    public final cs0 f5186c0;

    /* JADX INFO: renamed from: d */
    public Bundle f5187d;

    /* JADX INFO: renamed from: e */
    public Boolean f5188e;

    /* JADX INFO: renamed from: m */
    public Bundle f5190m;

    /* JADX INFO: renamed from: n */
    public hs0 f5191n;

    /* JADX INFO: renamed from: p */
    public int f5193p;

    /* JADX INFO: renamed from: r */
    public boolean f5195r;

    /* JADX INFO: renamed from: s */
    public boolean f5196s;

    /* JADX INFO: renamed from: t */
    public boolean f5197t;

    /* JADX INFO: renamed from: u */
    public boolean f5198u;

    /* JADX INFO: renamed from: v */
    public boolean f5199v;

    /* JADX INFO: renamed from: w */
    public boolean f5200w;

    /* JADX INFO: renamed from: x */
    public int f5201x;

    /* JADX INFO: renamed from: y */
    public at0 f5202y;

    /* JADX INFO: renamed from: z */
    public js0 f5203z;

    /* JADX INFO: renamed from: a */
    public int f5181a = -1;

    /* JADX INFO: renamed from: f */
    public String f5189f = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: o */
    public String f5192o = null;

    /* JADX INFO: renamed from: q */
    public Boolean f5194q = null;

    /* JADX INFO: renamed from: A */
    public at0 f5155A = new at0();

    /* JADX INFO: renamed from: K */
    public boolean f5165K = true;

    /* JADX INFO: renamed from: P */
    public boolean f5170P = true;

    public hs0() {
        new RunnableC0479j1(this, 14);
        this.f5176V = wb1.f13812e;
        this.f5179Y = new lp1();
        this.f5182a0 = new AtomicInteger();
        this.f5184b0 = new ArrayList();
        this.f5186c0 = new cs0(this);
        m3859t();
    }

    /* JADX INFO: renamed from: A */
    public void mo3837A(int i, int i2, Intent intent) {
        if (at0.m668F(2)) {
            toString();
            Objects.toString(intent);
        }
    }

    /* JADX INFO: renamed from: B */
    public void mo984B(Context context) {
        this.f5166L = true;
        js0 js0Var = this.f5203z;
        if ((js0Var == null ? null : js0Var.f6389m) != null) {
            this.f5166L = true;
        }
    }

    /* JADX INFO: renamed from: C */
    public void mo985C(Bundle bundle) {
        Bundle bundle2;
        this.f5166L = true;
        Bundle bundle3 = this.f5183b;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.f5155A.m686S(bundle2);
            at0 at0Var = this.f5155A;
            at0Var.f970E = false;
            at0Var.f971F = false;
            at0Var.f977L.f3172g = false;
            at0Var.m715t(1);
        }
        at0 at0Var2 = this.f5155A;
        if (at0Var2.f997s >= 1) {
            return;
        }
        at0Var2.f970E = false;
        at0Var2.f971F = false;
        at0Var2.f977L.f3172g = false;
        at0Var2.m715t(1);
    }

    /* JADX INFO: renamed from: D */
    public View mo2099D(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    /* JADX INFO: renamed from: E */
    public void mo3838E() {
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: F */
    public void mo986F() {
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: G */
    public void mo987G() {
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: H */
    public LayoutInflater mo988H(Bundle bundle) {
        js0 js0Var = this.f5203z;
        if (js0Var == null) {
            C0933v1.m7860g("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        ks0 ks0Var = js0Var.f6393q;
        LayoutInflater layoutInflaterCloneInContext = ks0Var.getLayoutInflater().cloneInContext(ks0Var);
        layoutInflaterCloneInContext.setFactory2(this.f5155A.f984f);
        return layoutInflaterCloneInContext;
    }

    /* JADX INFO: renamed from: I */
    public void mo2100I() {
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: J */
    public void mo2101J() {
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: L */
    public void mo990L() {
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: M */
    public void mo991M() {
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: N */
    public void mo992N(Bundle bundle) {
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: O */
    public void mo993O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f5155A.m680M();
        this.f5200w = true;
        this.f5178X = new mt0(this, mo3848g(), new RunnableC0590m1(this, 19));
        View viewMo2099D = mo2099D(layoutInflater, viewGroup, bundle);
        this.f5168N = viewMo2099D;
        mt0 mt0Var = this.f5178X;
        if (viewMo2099D == null) {
            if (mt0Var.f8017d == null) {
                this.f5178X = null;
                return;
            } else {
                C0933v1.m7860g("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            }
        }
        mt0Var.m5459c();
        if (at0.m668F(3)) {
            Objects.toString(this.f5168N);
            toString();
        }
        View view = this.f5168N;
        mt0 mt0Var2 = this.f5178X;
        view.getClass();
        view.setTag(R.id.view_tree_lifecycle_owner, mt0Var2);
        View view2 = this.f5168N;
        mt0 mt0Var3 = this.f5178X;
        view2.getClass();
        view2.setTag(R.id.view_tree_view_model_store_owner, mt0Var3);
        View view3 = this.f5168N;
        mt0 mt0Var4 = this.f5178X;
        view3.getClass();
        view3.setTag(R.id.view_tree_saved_state_registry_owner, mt0Var4);
        this.f5179Y.m5122h(this.f5178X);
    }

    /* JADX INFO: renamed from: P */
    public final bs0 m3839P(InterfaceC0057b4 interfaceC0057b4, cy0 cy0Var) {
        C0777qv c0777qv = new C0777qv(this, 19);
        if (this.f5181a > 1) {
            C0933v1.m7860g(hl0.m3741f("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
            return null;
        }
        AtomicReference atomicReference = new AtomicReference();
        es0 es0Var = new es0(this, c0777qv, atomicReference, cy0Var, interfaceC0057b4);
        if (this.f5181a >= 0) {
            es0Var.mo1879a();
        } else {
            this.f5184b0.add(es0Var);
        }
        return new bs0(atomicReference);
    }

    /* JADX INFO: renamed from: Q */
    public final ks0 m3840Q() {
        ks0 ks0VarM3852m = m3852m();
        if (ks0VarM3852m != null) {
            return ks0VarM3852m;
        }
        C0933v1.m7860g(hl0.m3741f("Fragment ", this, " not attached to an activity."));
        return null;
    }

    /* JADX INFO: renamed from: R */
    public final Context m3841R() {
        Context contextM3854o = m3854o();
        if (contextM3854o != null) {
            return contextM3854o;
        }
        C0933v1.m7860g(hl0.m3741f("Fragment ", this, " not attached to a context."));
        return null;
    }

    /* JADX INFO: renamed from: S */
    public final View m3842S() {
        View view = this.f5168N;
        if (view != null) {
            return view;
        }
        C0933v1.m7860g(hl0.m3741f("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
        return null;
    }

    /* JADX INFO: renamed from: T */
    public final void m3843T(int i, int i2, int i3, int i4) {
        if (this.f5171Q == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        m3851l().f4191b = i;
        m3851l().f4192c = i2;
        m3851l().f4193d = i3;
        m3851l().f4194e = i4;
    }

    /* JADX INFO: renamed from: U */
    public final void m3844U(Bundle bundle) {
        at0 at0Var = this.f5202y;
        if (at0Var != null) {
            if (at0Var == null ? false : at0Var.m678K()) {
                C0933v1.m7860g("Fragment already added and state has been saved");
                return;
            }
        }
        this.f5190m = bundle;
    }

    /* JADX INFO: renamed from: V */
    public final void m3845V(Intent intent) {
        js0 js0Var = this.f5203z;
        if (js0Var != null) {
            js0Var.f6390n.startActivity(intent, null);
        } else {
            C0933v1.m7860g(hl0.m3741f("Fragment ", this, " not attached to Activity"));
        }
    }

    @Override // p000.rc2
    /* JADX INFO: renamed from: b */
    public final ev1 mo3846b() {
        return (ev1) this.f5180Z.f3683c;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // p000.m11
    /* JADX INFO: renamed from: f */
    public final jp1 mo3847f() {
        Application application;
        Context applicationContext = m3841R().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && at0.m668F(3)) {
            Objects.toString(m3841R().getApplicationContext());
        }
        jp1 jp1Var = new jp1(0);
        LinkedHashMap linkedHashMap = jp1Var.f3a;
        if (application != null) {
            linkedHashMap.put(qz2.f11300f, application);
        }
        linkedHashMap.put(yx0.f15145c, this);
        linkedHashMap.put(yx0.f15146d, this);
        Bundle bundle = this.f5190m;
        if (bundle != null) {
            linkedHashMap.put(yx0.f15147e, bundle);
        }
        return jp1Var;
    }

    @Override // p000.tz2
    /* JADX INFO: renamed from: g */
    public final sz2 mo3848g() {
        if (this.f5202y == null) {
            C0933v1.m7860g("Can't access ViewModels from detached fragment");
            return null;
        }
        if (m3856q() == 1) {
            C0933v1.m7860g("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.f5202y.f977L.f3169d;
        sz2 sz2Var = (sz2) map.get(this.f5189f);
        if (sz2Var != null) {
            return sz2Var;
        }
        sz2 sz2Var2 = new sz2();
        map.put(this.f5189f, sz2Var2);
        return sz2Var2;
    }

    /* JADX INFO: renamed from: h */
    public Activity m3849h() {
        return m3852m();
    }

    @Override // p000.hc1
    /* JADX INFO: renamed from: i */
    public final jc1 mo3682i() {
        return this.f5177W;
    }

    /* JADX INFO: renamed from: j */
    public ay0 mo995j() {
        return new ds0(this);
    }

    /* JADX INFO: renamed from: k */
    public void mo3850k(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f5157C));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f5158D));
        printWriter.print(" mTag=");
        printWriter.println(this.f5159E);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f5181a);
        printWriter.print(" mWho=");
        printWriter.print(this.f5189f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f5201x);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f5195r);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f5196s);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f5197t);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f5198u);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f5160F);
        printWriter.print(" mDetached=");
        printWriter.print(this.f5161G);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f5165K);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f5164J);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f5162H);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f5170P);
        if (this.f5202y != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f5202y);
        }
        if (this.f5203z != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f5203z);
        }
        if (this.f5156B != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f5156B);
        }
        if (this.f5190m != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f5190m);
        }
        if (this.f5183b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f5183b);
        }
        if (this.f5185c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f5185c);
        }
        if (this.f5187d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f5187d);
        }
        hs0 hs0VarM3858s = m3858s(false);
        if (hs0VarM3858s != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(hs0VarM3858s);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f5193p);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        fs0 fs0Var = this.f5171Q;
        printWriter.println(fs0Var == null ? false : fs0Var.f4190a);
        fs0 fs0Var2 = this.f5171Q;
        if ((fs0Var2 == null ? 0 : fs0Var2.f4191b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            fs0 fs0Var3 = this.f5171Q;
            printWriter.println(fs0Var3 == null ? 0 : fs0Var3.f4191b);
        }
        fs0 fs0Var4 = this.f5171Q;
        if ((fs0Var4 == null ? 0 : fs0Var4.f4192c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            fs0 fs0Var5 = this.f5171Q;
            printWriter.println(fs0Var5 == null ? 0 : fs0Var5.f4192c);
        }
        fs0 fs0Var6 = this.f5171Q;
        if ((fs0Var6 == null ? 0 : fs0Var6.f4193d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            fs0 fs0Var7 = this.f5171Q;
            printWriter.println(fs0Var7 == null ? 0 : fs0Var7.f4193d);
        }
        fs0 fs0Var8 = this.f5171Q;
        if ((fs0Var8 == null ? 0 : fs0Var8.f4194e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            fs0 fs0Var9 = this.f5171Q;
            printWriter.println(fs0Var9 != null ? fs0Var9.f4194e : 0);
        }
        if (this.f5167M != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f5167M);
        }
        if (this.f5168N != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f5168N);
        }
        if (m3854o() != null) {
            new te0(this, mo3848g()).m7530z(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f5155A + ":");
        this.f5155A.m717v(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    /* JADX INFO: renamed from: l */
    public final fs0 m3851l() {
        if (this.f5171Q == null) {
            fs0 fs0Var = new fs0();
            Object obj = f5154d0;
            fs0Var.f4196g = obj;
            fs0Var.f4197h = obj;
            fs0Var.f4198i = obj;
            fs0Var.f4199j = 1.0f;
            fs0Var.f4200k = null;
            this.f5171Q = fs0Var;
        }
        return this.f5171Q;
    }

    /* JADX INFO: renamed from: m */
    public final ks0 m3852m() {
        js0 js0Var = this.f5203z;
        if (js0Var == null) {
            return null;
        }
        return js0Var.f6389m;
    }

    /* JADX INFO: renamed from: n */
    public final at0 m3853n() {
        if (this.f5203z != null) {
            return this.f5155A;
        }
        C0933v1.m7860g(hl0.m3741f("Fragment ", this, " has not been attached yet."));
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final Context m3854o() {
        js0 js0Var = this.f5203z;
        if (js0Var == null) {
            return null;
        }
        return js0Var.f6390n;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f5166L = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m3840Q().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: p */
    public final LayoutInflater m3855p() {
        LayoutInflater layoutInflater = this.f5173S;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterMo988H = mo988H(null);
        this.f5173S = layoutInflaterMo988H;
        return layoutInflaterMo988H;
    }

    /* JADX INFO: renamed from: q */
    public final int m3856q() {
        wb1 wb1Var = this.f5176V;
        return (wb1Var == wb1.f13809b || this.f5156B == null) ? wb1Var.ordinal() : Math.min(wb1Var.ordinal(), this.f5156B.m3856q());
    }

    /* JADX INFO: renamed from: r */
    public final at0 m3857r() {
        at0 at0Var = this.f5202y;
        if (at0Var != null) {
            return at0Var;
        }
        C0933v1.m7860g(hl0.m3741f("Fragment ", this, " not associated with a fragment manager."));
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final hs0 m3858s(boolean z) {
        String str;
        if (z) {
            it0 it0Var = jt0.f6404a;
            jt0.m4584b(new hx0(this, "Attempting to get target fragment from fragment " + this));
            jt0.m4583a(this).getClass();
        }
        hs0 hs0Var = this.f5191n;
        if (hs0Var != null) {
            return hs0Var;
        }
        at0 at0Var = this.f5202y;
        if (at0Var == null || (str = this.f5192o) == null) {
            return null;
        }
        return at0Var.f981c.m4085y(str);
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.f5203z == null) {
            C0933v1.m7860g(hl0.m3741f("Fragment ", this, " not attached to Activity"));
            return;
        }
        at0 at0VarM3857r = m3857r();
        if (at0VarM3857r.f1004z != null) {
            String str = this.f5189f;
            xs0 xs0Var = new xs0();
            xs0Var.f14581a = str;
            xs0Var.f14582b = i;
            at0VarM3857r.f968C.addLast(xs0Var);
            at0VarM3857r.f1004z.mo1190a(intent);
            return;
        }
        js0 js0Var = at0VarM3857r.f998t;
        if (i == -1) {
            js0Var.f6390n.startActivity(intent, null);
        } else {
            js0Var.getClass();
            C0933v1.m7860g("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m3859t() {
        this.f5177W = new jc1(this);
        this.f5180Z = new ev1(new qc2(this, new C0331f(this, 13)), 19);
        ArrayList arrayList = this.f5184b0;
        cs0 cs0Var = this.f5186c0;
        if (arrayList.contains(cs0Var)) {
            return;
        }
        if (this.f5181a >= 0) {
            cs0Var.mo1879a();
        } else {
            arrayList.add(cs0Var);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f5189f);
        if (this.f5157C != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f5157C));
        }
        if (this.f5159E != null) {
            sb.append(" tag=");
            sb.append(this.f5159E);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m3860u() {
        m3859t();
        this.f5175U = this.f5189f;
        this.f5189f = UUID.randomUUID().toString();
        this.f5195r = false;
        this.f5196s = false;
        this.f5197t = false;
        this.f5198u = false;
        this.f5199v = false;
        this.f5201x = 0;
        this.f5202y = null;
        this.f5155A = new at0();
        this.f5203z = null;
        this.f5157C = 0;
        this.f5158D = 0;
        this.f5159E = null;
        this.f5160F = false;
        this.f5161G = false;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m3861v() {
        return this.f5203z != null && this.f5195r;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m3862w() {
        if (this.f5160F) {
            return true;
        }
        at0 at0Var = this.f5202y;
        if (at0Var != null) {
            hs0 hs0Var = this.f5156B;
            at0Var.getClass();
            if (hs0Var == null ? false : hs0Var.m3862w()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m3863x() {
        return this.f5201x > 0;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m3864y() {
        View view;
        return (!m3861v() || m3862w() || (view = this.f5168N) == null || view.getWindowToken() == null || this.f5168N.getVisibility() != 0) ? false : true;
    }

    /* JADX INFO: renamed from: z */
    public void mo996z() {
        this.f5166L = true;
    }

    /* JADX INFO: renamed from: K */
    public void mo989K(Bundle bundle) {
    }
}
