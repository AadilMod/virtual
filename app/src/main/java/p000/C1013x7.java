package p000;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: renamed from: x7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1013x7 {

    /* JADX INFO: renamed from: a */
    public final TextView f14267a;

    /* JADX INFO: renamed from: b */
    public final w73 f14268b;

    public C1013x7(TextView textView) {
        this.f14267a = textView;
        w73 w73Var = new w73();
        w73Var.f13766a = new xe0(textView);
        this.f14268b = w73Var;
    }

    /* JADX INFO: renamed from: a */
    public final InputFilter[] m8478a(InputFilter[] inputFilterArr) {
        return ((k61) this.f14268b.f13766a).mo4688h(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public final void m8479b(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.f14267a.getContext().obtainStyledAttributes(attributeSet, k32.f6513i, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m8481d(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8480c(boolean z) {
        ((k61) this.f14268b.f13766a).mo4690s(z);
    }

    /* JADX INFO: renamed from: d */
    public final void m8481d(boolean z) {
        ((k61) this.f14268b.f13766a).mo4691t(z);
    }
}
