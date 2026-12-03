package p000;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import com.aadil.virtual.R;
import com.google.firebase.inappmessaging.display.internal.layout.FiamFrameLayout;
import com.google.firebase.inappmessaging.model.MessageType;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m31 extends AbstractC0071bi {

    /* JADX INFO: renamed from: d */
    public FiamFrameLayout f7609d;

    /* JADX INFO: renamed from: e */
    public ImageView f7610e;

    /* JADX INFO: renamed from: f */
    public Button f7611f;

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: c */
    public final ImageView mo1051c() {
        return this.f7610e;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: d */
    public final ViewGroup mo1052d() {
        return this.f7609d;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: e */
    public final ViewTreeObserver.OnGlobalLayoutListener mo1053e(HashMap map, ym0 ym0Var) {
        View viewInflate = this.f1298c.inflate(R.layout.image, (ViewGroup) null);
        this.f7609d = (FiamFrameLayout) viewInflate.findViewById(R.id.image_root);
        this.f7610e = (ImageView) viewInflate.findViewById(R.id.image_view);
        this.f7611f = (Button) viewInflate.findViewById(R.id.collapse_button);
        ImageView imageView = this.f7610e;
        m41 m41Var = this.f1297b;
        imageView.setMaxHeight(m41Var.m5214a());
        this.f7610e.setMaxWidth(m41Var.m5215b());
        l41 l41Var = this.f1296a;
        if (l41Var.f7059a.equals(MessageType.IMAGE_ONLY)) {
            r31 r31Var = (r31) l41Var;
            ImageView imageView2 = this.f7610e;
            n31 n31Var = r31Var.f11353c;
            imageView2.setVisibility((n31Var == null || TextUtils.isEmpty(n31Var.f8173a)) ? 8 : 0);
            this.f7610e.setOnClickListener((View.OnClickListener) map.get(r31Var.f11354d));
        }
        this.f7609d.setDismissListener(ym0Var);
        this.f7611f.setOnClickListener(ym0Var);
        return null;
    }
}
