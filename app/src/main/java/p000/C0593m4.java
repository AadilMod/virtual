package p000;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: m4 */
/* JADX INFO: loaded from: classes.dex */
public final class C0593m4 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0749q4 f7614a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0630n4 f7615b;

    public C0593m4(C0630n4 c0630n4, C0749q4 c0749q4) {
        this.f7615b = c0630n4;
        this.f7614a = c0749q4;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0630n4 c0630n4 = this.f7615b;
        DialogInterface.OnClickListener onClickListener = c0630n4.f8196i;
        C0749q4 c0749q4 = this.f7614a;
        onClickListener.onClick(c0749q4.f10664b, i);
        if (c0630n4.f8198k) {
            return;
        }
        c0749q4.f10664b.dismiss();
    }
}
