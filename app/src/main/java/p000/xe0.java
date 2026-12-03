package p000;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class xe0 extends k61 {

    /* JADX INFO: renamed from: E */
    public final we0 f14363E;

    public xe0(TextView textView) {
        this.f14363E = new we0(textView);
    }

    @Override // p000.k61
    /* JADX INFO: renamed from: h */
    public final InputFilter[] mo4688h(InputFilter[] inputFilterArr) {
        return !(je0.f6153k != null) ? inputFilterArr : this.f14363E.mo4688h(inputFilterArr);
    }

    @Override // p000.k61
    /* JADX INFO: renamed from: k */
    public final boolean mo4689k() {
        return this.f14363E.f13856G;
    }

    @Override // p000.k61
    /* JADX INFO: renamed from: s */
    public final void mo4690s(boolean z) {
        if (je0.f6153k != null) {
            this.f14363E.mo4690s(z);
        }
    }

    @Override // p000.k61
    /* JADX INFO: renamed from: t */
    public final void mo4691t(boolean z) {
        boolean z2 = je0.f6153k != null;
        we0 we0Var = this.f14363E;
        if (z2) {
            we0Var.mo4691t(z);
        } else {
            we0Var.f13856G = z;
        }
    }

    @Override // p000.k61
    /* JADX INFO: renamed from: w */
    public final TransformationMethod mo4692w(TransformationMethod transformationMethod) {
        return !(je0.f6153k != null) ? transformationMethod : this.f14363E.mo4692w(transformationMethod);
    }
}
