package p000;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.aadil.virtual.R;
import com.google.firebase.inappmessaging.display.internal.layout.FiamCardView;
import com.google.firebase.inappmessaging.model.MessageType;
import java.util.HashMap;

/* JADX INFO: renamed from: mm */
/* JADX INFO: loaded from: classes.dex */
public final class C0611mm extends AbstractC0071bi {

    /* JADX INFO: renamed from: d */
    public FiamCardView f7905d;

    /* JADX INFO: renamed from: e */
    public AbstractC0799rg f7906e;

    /* JADX INFO: renamed from: f */
    public ScrollView f7907f;

    /* JADX INFO: renamed from: g */
    public Button f7908g;

    /* JADX INFO: renamed from: h */
    public Button f7909h;

    /* JADX INFO: renamed from: i */
    public ImageView f7910i;

    /* JADX INFO: renamed from: j */
    public TextView f7911j;

    /* JADX INFO: renamed from: k */
    public TextView f7912k;

    /* JADX INFO: renamed from: l */
    public C0648nm f7913l;

    /* JADX INFO: renamed from: m */
    public ym0 f7914m;

    /* JADX INFO: renamed from: n */
    public ViewTreeObserverOnGlobalLayoutListenerC0451i8 f7915n;

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: a */
    public final m41 mo1049a() {
        return this.f1297b;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: b */
    public final View.OnClickListener mo1050b() {
        return this.f7914m;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: c */
    public final ImageView mo1051c() {
        return this.f7910i;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: d */
    public final ViewGroup mo1052d() {
        return this.f7905d;
    }

    @Override // p000.AbstractC0071bi
    /* JADX INFO: renamed from: e */
    public final ViewTreeObserver.OnGlobalLayoutListener mo1053e(HashMap map, ym0 ym0Var) {
        C0109ck c0109ck;
        String str;
        View viewInflate = this.f1298c.inflate(R.layout.card, (ViewGroup) null);
        this.f7907f = (ScrollView) viewInflate.findViewById(R.id.body_scroll);
        this.f7908g = (Button) viewInflate.findViewById(R.id.primary_button);
        this.f7909h = (Button) viewInflate.findViewById(R.id.secondary_button);
        this.f7910i = (ImageView) viewInflate.findViewById(R.id.image_view);
        this.f7911j = (TextView) viewInflate.findViewById(R.id.message_body);
        this.f7912k = (TextView) viewInflate.findViewById(R.id.message_title);
        this.f7905d = (FiamCardView) viewInflate.findViewById(R.id.card_root);
        this.f7906e = (AbstractC0799rg) viewInflate.findViewById(R.id.card_content_root);
        l41 l41Var = this.f1296a;
        if (l41Var.f7059a.equals(MessageType.CARD)) {
            C0648nm c0648nm = (C0648nm) l41Var;
            up2 up2Var = c0648nm.f8527c;
            this.f7913l = c0648nm;
            this.f7912k.setText(up2Var.f12914a);
            this.f7912k.setTextColor(Color.parseColor(up2Var.f12915b));
            up2 up2Var2 = c0648nm.f8528d;
            if (up2Var2 == null || (str = up2Var2.f12914a) == null) {
                this.f7907f.setVisibility(8);
                this.f7911j.setVisibility(8);
            } else {
                this.f7907f.setVisibility(0);
                this.f7911j.setVisibility(0);
                this.f7911j.setText(str);
                this.f7911j.setTextColor(Color.parseColor(up2Var2.f12915b));
            }
            C0648nm c0648nm2 = this.f7913l;
            if (c0648nm2.f8532h == null && c0648nm2.f8533i == null) {
                this.f7910i.setVisibility(8);
            } else {
                this.f7910i.setVisibility(0);
            }
            C0648nm c0648nm3 = this.f7913l;
            C1045y2 c1045y2 = c0648nm3.f8530f;
            C1045y2 c1045y3 = c0648nm3.f8531g;
            AbstractC0071bi.m1048g(this.f7908g, c1045y2.f14687b);
            Button button = this.f7908g;
            View.OnClickListener onClickListener = (View.OnClickListener) map.get(c1045y2);
            if (button != null) {
                button.setOnClickListener(onClickListener);
            }
            this.f7908g.setVisibility(0);
            if (c1045y3 == null || (c0109ck = c1045y3.f14687b) == null) {
                this.f7909h.setVisibility(8);
            } else {
                AbstractC0071bi.m1048g(this.f7909h, c0109ck);
                Button button2 = this.f7909h;
                View.OnClickListener onClickListener2 = (View.OnClickListener) map.get(c1045y3);
                if (button2 != null) {
                    button2.setOnClickListener(onClickListener2);
                }
                this.f7909h.setVisibility(0);
            }
            ImageView imageView = this.f7910i;
            m41 m41Var = this.f1297b;
            imageView.setMaxHeight(m41Var.m5214a());
            this.f7910i.setMaxWidth(m41Var.m5215b());
            this.f7914m = ym0Var;
            this.f7905d.setDismissListener(ym0Var);
            AbstractC0071bi.m1047f(this.f7906e, this.f7913l.f8529e);
        }
        return this.f7915n;
    }
}
