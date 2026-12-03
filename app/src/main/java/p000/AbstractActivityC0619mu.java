package p000;

import android.app.Application;
import android.app.PictureInPictureUiState;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.aadil.virtual.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: mu */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC0619mu extends AbstractActivityC0582lu implements tz2, m11, rc2 {

    /* JADX INFO: renamed from: b */
    public final i12 f8036b;

    /* JADX INFO: renamed from: c */
    public final s31 f8037c;

    /* JADX INFO: renamed from: d */
    public final ev1 f8038d;

    /* JADX INFO: renamed from: e */
    public sz2 f8039e;

    /* JADX INFO: renamed from: f */
    public final ViewTreeObserverOnDrawListenerC0508ju f8040f;

    /* JADX INFO: renamed from: m */
    public final io2 f8041m;

    /* JADX INFO: renamed from: n */
    public final AtomicInteger f8042n;

    /* JADX INFO: renamed from: o */
    public final C0545ku f8043o;

    /* JADX INFO: renamed from: p */
    public final CopyOnWriteArrayList f8044p;

    /* JADX INFO: renamed from: q */
    public final CopyOnWriteArrayList f8045q;

    /* JADX INFO: renamed from: r */
    public final CopyOnWriteArrayList f8046r;

    /* JADX INFO: renamed from: s */
    public final CopyOnWriteArrayList f8047s;

    /* JADX INFO: renamed from: t */
    public final CopyOnWriteArrayList f8048t;

    /* JADX INFO: renamed from: u */
    public final CopyOnWriteArrayList f8049u;

    /* JADX INFO: renamed from: v */
    public final CopyOnWriteArrayList f8050v;

    /* JADX INFO: renamed from: w */
    public boolean f8051w;

    /* JADX INFO: renamed from: x */
    public boolean f8052x;

    /* JADX INFO: renamed from: y */
    public final io2 f8053y;

    /* JADX INFO: renamed from: z */
    public final io2 f8054z;

    public AbstractActivityC0619mu() {
        i12 i12Var = new i12();
        i12Var.f5332a = new CopyOnWriteArraySet();
        this.f8036b = i12Var;
        ks0 ks0Var = (ks0) this;
        int i = 1;
        this.f8037c = new s31(new RunnableC0252cu(ks0Var, i));
        qc2 qc2Var = new qc2(this, new C0331f(this, 13));
        ev1 ev1Var = new ev1(qc2Var, 19);
        this.f8038d = ev1Var;
        this.f8040f = new ViewTreeObserverOnDrawListenerC0508ju(ks0Var);
        this.f8041m = new io2(new C0288du(ks0Var, i));
        this.f8042n = new AtomicInteger();
        this.f8043o = new C0545ku(ks0Var);
        this.f8044p = new CopyOnWriteArrayList();
        this.f8045q = new CopyOnWriteArrayList();
        this.f8046r = new CopyOnWriteArrayList();
        this.f8047s = new CopyOnWriteArrayList();
        this.f8048t = new CopyOnWriteArrayList();
        this.f8049u = new CopyOnWriteArrayList();
        this.f8050v = new CopyOnWriteArrayList();
        this.f8053y = new io2(new C0288du(ks0Var, 2));
        jc1 jc1Var = this.f7459a;
        if (jc1Var == null) {
            C0933v1.m7860g("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        int i2 = 0;
        jc1Var.m4445a(new C0362fu(ks0Var, i2));
        this.f7459a.m4445a(new C0362fu(ks0Var, i));
        this.f7459a.m4445a(new o42(ks0Var, i));
        qc2Var.m6724a();
        yx0.m8967h(this);
        ((ev1) ev1Var.f3683c).m2825I("android:support:activity-result", new C0399gu(ks0Var, i2));
        m5465k(new C0436hu(ks0Var, i2));
        new io2(new C0288du(ks0Var, 3));
        this.f8054z = new io2(new C0288du(ks0Var, 4));
    }

    /* JADX INFO: renamed from: j */
    public static void m5464j(ks0 ks0Var) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!mb1.m5298b(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!mb1.m5298b(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m5467m();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f8040f.m4586a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // p000.rc2
    /* JADX INFO: renamed from: b */
    public final ev1 mo3846b() {
        return (ev1) this.f8038d.f3683c;
    }

    @Override // p000.m11
    /* JADX INFO: renamed from: f */
    public final jp1 mo3847f() {
        jp1 jp1Var = new jp1(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = jp1Var.f3a;
        if (application != null) {
            linkedHashMap.put(qz2.f11300f, getApplication());
        }
        linkedHashMap.put(yx0.f15145c, this);
        linkedHashMap.put(yx0.f15146d, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(yx0.f15147e, extras);
        }
        return jp1Var;
    }

    @Override // p000.tz2
    /* JADX INFO: renamed from: g */
    public final sz2 mo3848g() {
        if (getApplication() == null) {
            C0933v1.m7860g("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        if (this.f8039e == null) {
            C0471iu c0471iu = (C0471iu) getLastNonConfigurationInstance();
            if (c0471iu != null) {
                this.f8039e = c0471iu.f5816a;
            }
            if (this.f8039e == null) {
                this.f8039e = new sz2();
            }
        }
        sz2 sz2Var = this.f8039e;
        sz2Var.getClass();
        return sz2Var;
    }

    @Override // p000.hc1
    /* JADX INFO: renamed from: i */
    public final jc1 mo3682i() {
        return this.f7459a;
    }

    /* JADX INFO: renamed from: k */
    public final void m5465k(nu1 nu1Var) {
        i12 i12Var = this.f8036b;
        i12Var.getClass();
        AbstractActivityC0619mu abstractActivityC0619mu = (AbstractActivityC0619mu) i12Var.f5333b;
        if (abstractActivityC0619mu != null) {
            nu1Var.mo3882a(abstractActivityC0619mu);
        }
        ((CopyOnWriteArraySet) i12Var.f5332a).add(nu1Var);
    }

    /* JADX INFO: renamed from: l */
    public final mu1 m5466l() {
        return (mu1) this.f8054z.m4182a();
    }

    /* JADX INFO: renamed from: m */
    public final void m5467m() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.f8043o.m4866a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((m90) this.f8053y.m4182a()).m7579a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.f8044p.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((InterfaceC0049ax) it.next()).accept(configuration);
        }
    }

    @Override // p000.AbstractActivityC0582lu, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f8038d.m2822F(bundle);
        i12 i12Var = this.f8036b;
        i12Var.getClass();
        i12Var.f5333b = this;
        Iterator it = ((CopyOnWriteArraySet) i12Var.f5332a).iterator();
        while (it.hasNext()) {
            ((nu1) it.next()).mo3882a(this);
        }
        super.onCreate(bundle);
        int i = q72.f10794b;
        o72.m5816b(this);
        getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f8037c.f11802c).iterator();
        while (it.hasNext()) {
            ((us0) it.next()).f12980a.m705j();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.f8037c.f11802c).iterator();
            while (it.hasNext()) {
                if (((us0) it.next()).f12980a.m710o()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.f8051w = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.f8051w = false;
            Iterator it = this.f8047s.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((InterfaceC0049ax) it.next()).accept(new gp1(z));
            }
        } catch (Throwable th) {
            this.f8051w = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.f8046r.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((InterfaceC0049ax) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.f8037c.f11802c).iterator();
        while (it.hasNext()) {
            ((us0) it.next()).f12980a.m711p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.f8052x = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.f8052x = false;
            Iterator it = this.f8048t.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((InterfaceC0049ax) it.next()).accept(new vx1(z));
            }
        } catch (Throwable th) {
            this.f8052x = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        eh1 eh1Var;
        pictureInPictureUiState.getClass();
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        int i = Build.VERSION.SDK_INT;
        int i2 = 4;
        if (i >= 35) {
            pictureInPictureUiState.isStashed();
            pictureInPictureUiState.isTransitioningToPip();
            eh1Var = new eh1(i2);
        } else if (i >= 31) {
            pictureInPictureUiState.isStashed();
            eh1Var = new eh1(i2);
        } else {
            eh1Var = new eh1(i2);
        }
        Iterator it = this.f8049u.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((InterfaceC0049ax) it.next()).accept(eh1Var);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f8037c.f11802c).iterator();
        while (it.hasNext()) {
            ((us0) it.next()).f12980a.m714s();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.f8043o.m4866a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0471iu c0471iu;
        sz2 sz2Var = this.f8039e;
        if (sz2Var == null && (c0471iu = (C0471iu) getLastNonConfigurationInstance()) != null) {
            sz2Var = c0471iu.f5816a;
        }
        if (sz2Var == null) {
            return null;
        }
        C0471iu c0471iu2 = new C0471iu();
        c0471iu2.f5816a = sz2Var;
        return c0471iu2;
    }

    @Override // p000.AbstractActivityC0582lu, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        jc1 jc1Var = this.f7459a;
        if (jc1Var != null) {
            jc1Var.m4447c("setCurrentState");
            jc1Var.m4449e(wb1.f13810c);
        }
        super.onSaveInstanceState(bundle);
        this.f8038d.m2823G(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.f8045q.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((InterfaceC0049ax) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f8050v.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (v41.m7894p()) {
                v41.m7884c("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            qt0 qt0Var = (qt0) this.f8041m.m4182a();
            synchronized (qt0Var.f11126b) {
                try {
                    qt0Var.f11127c = true;
                    ArrayList arrayList = qt0Var.f11128d;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((tt0) obj).invoke();
                    }
                    qt0Var.f11128d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        m5467m();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f8040f.m4586a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m5467m();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f8040f.m4586a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m5467m();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f8040f.m4586a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.f8051w) {
            return;
        }
        Iterator it = this.f8047s.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((InterfaceC0049ax) it.next()).accept(new gp1(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.f8052x) {
            return;
        }
        Iterator it = this.f8048t.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((InterfaceC0049ax) it.next()).accept(new vx1(z));
        }
    }
}
