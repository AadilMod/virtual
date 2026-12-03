package p000;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.google.firebase.inappmessaging.display.internal.layout.FiamRelativeLayout;
import com.google.firebase.inappmessaging.model.MessageType;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class zn1 extends AbstractC0071bi {

    /* JADX INFO: renamed from: d */
    public FiamRelativeLayout f15656d;

    /* JADX INFO: renamed from: e */
    public ViewGroup f15657e;

    /* JADX INFO: renamed from: f */
    public ScrollView f15658f;

    /* JADX INFO: renamed from: g */
    public Button f15659g;

    /* JADX INFO: renamed from: h */
    public View f15660h;

    /* JADX INFO: renamed from: i */
    public ImageView f15661i;

    /* JADX INFO: renamed from: j */
    public TextView f15662j;

    /* JADX INFO: renamed from: k */
    public TextView f15663k;

    /* JADX INFO: renamed from: l */
    public ao1 f15664l;

    /* JADX INFO: renamed from: m */
    public ViewTreeObserverOnGlobalLayoutListenerC0451i8 f15665m;

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: a */
    public final m41 mo1049a() {
        return this.f1297b;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: c */
    public final ImageView mo1051c() {
        return this.f15661i;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: d */
    public final ViewGroup mo1052d() {
        return this.f15656d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00dd  */
    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: e */
    public final ViewTreeObserver.OnGlobalLayoutListener mo1053e(HashMap map, ym0 ym0Var) {
        C0109ck c0109ck;
        View viewInflate = this.f1298c.inflate(R.layout.modal, (ViewGroup) null);
        this.f15658f = (ScrollView) viewInflate.findViewById(R.id.body_scroll);
        this.f15659g = (Button) viewInflate.findViewById(R.id.button);
        this.f15660h = viewInflate.findViewById(R.id.collapse_button);
        this.f15661i = (ImageView) viewInflate.findViewById(R.id.image_view);
        this.f15662j = (TextView) viewInflate.findViewById(R.id.message_body);
        this.f15663k = (TextView) viewInflate.findViewById(R.id.message_title);
        this.f15656d = (FiamRelativeLayout) viewInflate.findViewById(R.id.modal_root);
        this.f15657e = (ViewGroup) viewInflate.findViewById(R.id.modal_content_root);
        l41 l41Var = this.f1296a;
        if (l41Var.f7059a.equals(MessageType.MODAL)) {
            ao1 ao1Var = (ao1) l41Var;
            this.f15664l = ao1Var;
            n31 n31Var = ao1Var.f896e;
            up2 up2Var = ao1Var.f895d;
            up2 up2Var2 = ao1Var.f894c;
            if (n31Var == null || TextUtils.isEmpty(n31Var.f8173a)) {
                this.f15661i.setVisibility(8);
            } else {
                this.f15661i.setVisibility(0);
            }
            if (up2Var2 != null) {
                String str = up2Var2.f12915b;
                String str2 = up2Var2.f12914a;
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                TextView textView = this.f15663k;
                if (zIsEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    this.f15663k.setText(str2);
                }
                if (!TextUtils.isEmpty(str)) {
                    this.f15663k.setTextColor(Color.parseColor(str));
                }
            }
            if (up2Var != null) {
                String str3 = up2Var.f12914a;
                if (TextUtils.isEmpty(str3)) {
                    this.f15658f.setVisibility(8);
                    this.f15662j.setVisibility(8);
                } else {
                    this.f15658f.setVisibility(0);
                    this.f15662j.setVisibility(0);
                    this.f15662j.setTextColor(Color.parseColor(up2Var.f12915b));
                    this.f15662j.setText(str3);
                }
            } else {
                this.f15658f.setVisibility(8);
                this.f15662j.setVisibility(8);
            }
            C1045y2 c1045y2 = this.f15664l.f897f;
            if (c1045y2 == null || (c0109ck = c1045y2.f14687b) == null || TextUtils.isEmpty(c0109ck.f1725a.f12914a)) {
                this.f15659g.setVisibility(8);
            } else {
                AbstractC0071bi.m1048g(this.f15659g, c0109ck);
                Button button = this.f15659g;
                View.OnClickListener onClickListener = (View.OnClickListener) map.get(this.f15664l.f897f);
                if (button != null) {
                    button.setOnClickListener(onClickListener);
                }
                this.f15659g.setVisibility(0);
            }
            ImageView imageView = this.f15661i;
            m41 m41Var = this.f1297b;
            imageView.setMaxHeight(m41Var.m5214a());
            this.f15661i.setMaxWidth(m41Var.m5215b());
            this.f15660h.setOnClickListener(ym0Var);
            this.f15656d.setDismissListener(ym0Var);
            AbstractC0071bi.m1047f(this.f15657e, this.f15664l.f898g);
        }
        return this.f15665m;
    }
}
