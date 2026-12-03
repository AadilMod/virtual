package p000;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class ew1 extends ag0 {

    /* JADX INFO: renamed from: e */
    public final int f3687e;

    /* JADX INFO: renamed from: f */
    public EditText f3688f;

    /* JADX INFO: renamed from: g */
    public final ViewOnClickListenerC1061yi f3689g;

    public ew1(zf0 zf0Var, int i) {
        super(zf0Var);
        this.f3687e = R.drawable.design_password_eye;
        this.f3689g = new ViewOnClickListenerC1061yi(this, 5);
        if (i != 0) {
            this.f3687e = i;
        }
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: b */
    public final void mo184b() {
        m198p();
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: c */
    public final int mo185c() {
        return R.string.password_toggle_content_description;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: d */
    public final int mo186d() {
        return this.f3687e;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: f */
    public final View.OnClickListener mo188f() {
        return this.f3689g;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: j */
    public final boolean mo192j() {
        return true;
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: k */
    public final boolean mo193k() {
        EditText editText = this.f3688f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: l */
    public final void mo194l(EditText editText) {
        this.f3688f = editText;
        m198p();
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: q */
    public final void mo199q() {
        EditText editText = this.f3688f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f3688f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // p000.ag0
    /* JADX INFO: renamed from: r */
    public final void mo200r() {
        EditText editText = this.f3688f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
