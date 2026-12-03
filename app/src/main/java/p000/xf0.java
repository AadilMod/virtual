package p000;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class xf0 implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14371a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14372b;

    public /* synthetic */ xf0(Object obj, int i) {
        this.f14371a = i;
        this.f14372b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i = this.f14371a;
        Object obj = this.f14372b;
        switch (i) {
            case 0:
                ((zf0) obj).m9148a().mo183a();
                break;
            case 1:
                ((TextInputLayout) obj).setError(null);
                break;
            default:
                mo1 mo1Var = (mo1) obj;
                String string = editable != null ? editable.toString() : null;
                if (string == null) {
                    string = "";
                }
                String string2 = al2.m275d0(string).toString();
                mo1Var.f7948g0 = string2;
                z10 z10Var = mo1Var.f7946e0;
                if (z10Var != null) {
                    ((TextView) z10Var.f15203b).setVisibility(string2.length() > 0 ? 0 : 8);
                }
                mo1Var.m5388W();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.f14371a) {
            case 0:
                ((zf0) this.f14372b).m9148a().mo184b();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.f14371a;
    }

    /* JADX INFO: renamed from: a */
    private final void m8542a(int i, int i2, int i3, CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: b */
    private final void m8543b(int i, int i2, int i3, CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: c */
    private final void m8544c(int i, int i2, int i3, CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: d */
    private final void m8545d(int i, int i2, int i3, CharSequence charSequence) {
    }

    /* JADX INFO: renamed from: e */
    private final void m8546e(int i, int i2, int i3, CharSequence charSequence) {
    }
}
