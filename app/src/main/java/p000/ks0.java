package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class ks0 extends AbstractActivityC0619mu {

    /* JADX INFO: renamed from: C */
    public boolean f6917C;

    /* JADX INFO: renamed from: D */
    public boolean f6918D;

    /* JADX INFO: renamed from: A */
    public final my0 f6915A = new my0(new js0(this), 17);

    /* JADX INFO: renamed from: B */
    public final jc1 f6916B = new jc1(this);

    /* JADX INFO: renamed from: E */
    public boolean f6919E = true;

    public ks0() {
        ((ev1) this.f8038d.f3683c).m2825I("android:support:lifecycle", new C0399gu(this, 1));
        final int i = 0;
        this.f8044p.add(new InterfaceC0049ax(this) { // from class: is0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ks0 f5810b;

            {
                this.f5810b = this;
            }

            @Override // p000.InterfaceC0049ax
            public final void accept(Object obj) {
                int i2 = i;
                ks0 ks0Var = this.f5810b;
                switch (i2) {
                    case 0:
                        ks0Var.f6915A.m5487H();
                        break;
                    default:
                        ks0Var.f6915A.m5487H();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.f8046r.add(new InterfaceC0049ax(this) { // from class: is0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ks0 f5810b;

            {
                this.f5810b = this;
            }

            @Override // p000.InterfaceC0049ax
            public final void accept(Object obj) {
                int i3 = i2;
                ks0 ks0Var = this.f5810b;
                switch (i3) {
                    case 0:
                        ks0Var.f6915A.m5487H();
                        break;
                    default:
                        ks0Var.f6915A.m5487H();
                        break;
                }
            }
        });
        m5465k(new C0436hu(this, 1));
    }

    /* JADX INFO: renamed from: o */
    public static boolean m4863o(at0 at0Var) {
        boolean zM4863o = false;
        for (hs0 hs0Var : at0Var.f981c.m4039L()) {
            if (hs0Var != null) {
                js0 js0Var = hs0Var.f5203z;
                if ((js0Var == null ? null : js0Var.f6393q) != null) {
                    zM4863o |= m4863o(hs0Var.m3853n());
                }
                mt0 mt0Var = hs0Var.f5178X;
                wb1 wb1Var = wb1.f13810c;
                wb1 wb1Var2 = wb1.f13811d;
                if (mt0Var != null) {
                    mt0Var.m5459c();
                    if (mt0Var.f8017d.f6123c.compareTo(wb1Var2) >= 0) {
                        jc1 jc1Var = hs0Var.f5178X.f8017d;
                        jc1Var.m4447c("setCurrentState");
                        jc1Var.m4449e(wb1Var);
                        zM4863o = true;
                    }
                }
                if (hs0Var.f5177W.f6123c.compareTo(wb1Var2) >= 0) {
                    jc1 jc1Var2 = hs0Var.f5177W;
                    jc1Var2.m4447c("setCurrentState");
                    jc1Var2.m4449e(wb1Var);
                    zM4863o = true;
                }
            }
        }
        return zM4863o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0046  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.f6917C);
        printWriter.print(" mResumed=");
        printWriter.print(this.f6918D);
        printWriter.print(" mStopped=");
        printWriter.print(this.f6919E);
        if (getApplication() != null) {
            new te0(this, mo3848g()).m7530z(str3, printWriter);
        }
        ((js0) this.f6915A.f8105b).f6392p.m717v(str, fileDescriptor, printWriter, strArr);
    }

    /* JADX INFO: renamed from: n */
    public final at0 m4864n() {
        return ((js0) this.f6915A.f8105b).f6392p;
    }

    @Override // p000.AbstractActivityC0619mu, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.f6915A.m5487H();
        super.onActivityResult(i, i2, intent);
    }

    @Override // p000.AbstractActivityC0619mu, p000.AbstractActivityC0582lu, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6916B.m4448d(vb1.ON_CREATE);
        at0 at0Var = ((js0) this.f6915A.f8105b).f6392p;
        at0Var.f970E = false;
        at0Var.f971F = false;
        at0Var.f977L.f3172g = false;
        at0Var.m715t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((js0) this.f6915A.f8105b).f6392p.f984f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() throws Exception {
        super.onDestroy();
        ((js0) this.f6915A.f8105b).f6392p.m706k();
        this.f6916B.m4448d(vb1.ON_DESTROY);
    }

    @Override // p000.AbstractActivityC0619mu, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((js0) this.f6915A.f8105b).f6392p.m704i();
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f6918D = false;
        ((js0) this.f6915A.f8105b).f6392p.m715t(5);
        this.f6916B.m4448d(vb1.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f6916B.m4448d(vb1.ON_RESUME);
        at0 at0Var = ((js0) this.f6915A.f8105b).f6392p;
        at0Var.f970E = false;
        at0Var.f971F = false;
        at0Var.f977L.f3172g = false;
        at0Var.m715t(7);
    }

    @Override // p000.AbstractActivityC0619mu, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.f6915A.m5487H();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        my0 my0Var = this.f6915A;
        my0Var.m5487H();
        super.onResume();
        this.f6918D = true;
        ((js0) my0Var.f8105b).f6392p.m720y(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        my0 my0Var = this.f6915A;
        my0Var.m5487H();
        js0 js0Var = (js0) my0Var.f8105b;
        super.onStart();
        this.f6919E = false;
        if (!this.f6917C) {
            this.f6917C = true;
            at0 at0Var = js0Var.f6392p;
            at0Var.f970E = false;
            at0Var.f971F = false;
            at0Var.f977L.f3172g = false;
            at0Var.m715t(4);
        }
        js0Var.f6392p.m720y(true);
        this.f6916B.m4448d(vb1.ON_START);
        at0 at0Var2 = js0Var.f6392p;
        at0Var2.f970E = false;
        at0Var2.f971F = false;
        at0Var2.f977L.f3172g = false;
        at0Var2.m715t(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f6915A.m5487H();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f6919E = true;
        while (m4863o(m4864n())) {
        }
        at0 at0Var = ((js0) this.f6915A.f8105b).f6392p;
        at0Var.f971F = true;
        at0Var.f977L.f3172g = true;
        at0Var.m715t(4);
        this.f6916B.m4448d(vb1.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((js0) this.f6915A.f8105b).f6392p.f984f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }
}
