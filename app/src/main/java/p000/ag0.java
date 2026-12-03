package p000;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class ag0 {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f264a;

    /* JADX INFO: renamed from: b */
    public final zf0 f265b;

    /* JADX INFO: renamed from: c */
    public final Context f266c;

    /* JADX INFO: renamed from: d */
    public final CheckableImageButton f267d;

    public ag0(zf0 zf0Var) {
        this.f264a = zf0Var.f15442a;
        this.f265b = zf0Var;
        this.f266c = zf0Var.getContext();
        this.f267d = zf0Var.f15448m;
    }

    /* JADX INFO: renamed from: c */
    public int mo185c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public int mo186d() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public View.OnFocusChangeListener mo187e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public View.OnClickListener mo188f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public View.OnFocusChangeListener mo189g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public AccessibilityManager.TouchExplorationStateChangeListener mo190h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo191i(int i) {
        return true;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo192j() {
        return this instanceof ed0;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo193k() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m198p() {
        this.f265b.m9152e(false);
    }

    /* JADX INFO: renamed from: a */
    public void mo183a() {
    }

    /* JADX INFO: renamed from: b */
    public void mo184b() {
    }

    /* JADX INFO: renamed from: q */
    public void mo199q() {
    }

    /* JADX INFO: renamed from: r */
    public void mo200r() {
    }

    /* JADX INFO: renamed from: l */
    public void mo194l(EditText editText) {
    }

    /* JADX INFO: renamed from: m */
    public void mo195m(C0517k2 c0517k2) {
    }

    /* JADX INFO: renamed from: n */
    public void mo196n(AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: o */
    public void mo197o(boolean z) {
    }
}
