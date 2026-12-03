package p000;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class we0 extends k61 {

    /* JADX INFO: renamed from: E */
    public final TextView f13854E;

    /* JADX INFO: renamed from: F */
    public final re0 f13855F;

    /* JADX INFO: renamed from: G */
    public boolean f13856G = true;

    public we0(TextView textView) {
        this.f13854E = textView;
        this.f13855F = new re0(textView);
    }

    @Override // p000.k61
    /* JADX INFO: renamed from: h */
    public final InputFilter[] mo4688h(InputFilter[] inputFilterArr) {
        if (!this.f13856G) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof re0) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            re0 re0Var = this.f13855F;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = re0Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == re0Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // p000.k61
    /* JADX INFO: renamed from: k */
    public final boolean mo4689k() {
        return this.f13856G;
    }

    @Override // p000.k61
    /* JADX INFO: renamed from: s */
    public final void mo4690s(boolean z) {
        if (z) {
            TextView textView = this.f13854E;
            textView.setTransformationMethod(mo4692w(textView.getTransformationMethod()));
        }
    }

    @Override // p000.k61
    /* JADX INFO: renamed from: t */
    public final void mo4691t(boolean z) {
        this.f13856G = z;
        TextView textView = this.f13854E;
        textView.setTransformationMethod(mo4692w(textView.getTransformationMethod()));
        textView.setFilters(mo4688h(textView.getFilters()));
    }

    @Override // p000.k61
    /* JADX INFO: renamed from: w */
    public final TransformationMethod mo4692w(TransformationMethod transformationMethod) {
        if (this.f13856G) {
            return ((transformationMethod instanceof af0) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new af0(transformationMethod);
        }
        return transformationMethod instanceof af0 ? ((af0) transformationMethod).f230a : transformationMethod;
    }
}
