package p000;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: loaded from: classes.dex */
public final class r80 implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ o51 f11400a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ w52 f11401b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ o80 f11402c;

    public r80(o51 o51Var, w52 w52Var, o80 o80Var) {
        this.f11400a = o51Var;
        this.f11401b = w52Var;
        this.f11402c = o80Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        s80.m7222c0(this.f11400a, this.f11401b, this.f11402c);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
