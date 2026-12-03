package p000;

import android.view.View;
import android.widget.AdapterView;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

/* JADX INFO: renamed from: l8 */
/* JADX INFO: loaded from: classes.dex */
public final class C0560l8 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7114a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7115b;

    public /* synthetic */ C0560l8(Object obj, int i) {
        this.f7114a = i;
        this.f7115b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        int i2 = this.f7114a;
        Object obj = this.f7115b;
        switch (i2) {
            case 0:
                C0634n8 c0634n8 = (C0634n8) obj;
                C0754q8 c0754q8 = c0634n8.f8282M;
                c0754q8.setSelection(i);
                if (c0754q8.getOnItemClickListener() != null) {
                    c0754q8.performItemClick(view, i, c0634n8.f8279J.getItemId(i));
                }
                c0634n8.dismiss();
                break;
            default:
                MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) obj;
                yd1 yd1Var = materialAutoCompleteTextView.f2166e;
                if (i < 0) {
                    item = !yd1Var.f14892F.isShowing() ? null : yd1Var.f14895c.getSelectedItem();
                } else {
                    item = materialAutoCompleteTextView.getAdapter().getItem(i);
                }
                materialAutoCompleteTextView.setText(materialAutoCompleteTextView.convertSelectionToString(item), false);
                AdapterView.OnItemClickListener onItemClickListener = materialAutoCompleteTextView.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = !yd1Var.f14892F.isShowing() ? null : yd1Var.f14895c.getSelectedView();
                        i = !yd1Var.f14892F.isShowing() ? -1 : yd1Var.f14895c.getSelectedItemPosition();
                        j = !yd1Var.f14892F.isShowing() ? Long.MIN_VALUE : yd1Var.f14895c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(yd1Var.f14895c, view, i, j);
                }
                yd1Var.dismiss();
                break;
        }
    }
}
