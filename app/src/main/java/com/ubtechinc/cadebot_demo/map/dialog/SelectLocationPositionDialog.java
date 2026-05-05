package com.ubtechinc.cadebot_demo.map.dialog;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.map.adapter.SelectLocationPositionAdapter;
import com.ubtechinc.cadebot_demo.view.dialog.AutoSizeDialogFragment;
import com.ubtechinc.umap.data.MapElementType;
import com.ubtechinc.umap.data.Point;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SelectLocationPositionDialog extends AutoSizeDialogFragment {
    SelectLocationPositionAdapter adapter;
    List<Point> datas;
    RecyclerView listView;
    ISelectMapListener listener;

    public interface ISelectMapListener {
        void onSelectItem(Point point, String str);
    }

    @Override // com.ubtechinc.cadebot_demo.view.dialog.BaseDialogFragment
    public int getLayoutId() {
        return R.layout.dialog_common_select_item;
    }

    @Override // com.ubtechinc.cadebot_demo.view.dialog.BaseDialogFragment
    public void initView(View rootView) {
        this.listView = (RecyclerView) rootView.findViewById(R.id.list_view);
        AppCompatButton btnCancel = (AppCompatButton) rootView.findViewById(R.id.btn_cancel);
        AppCompatButton btnOk = (AppCompatButton) rootView.findViewById(R.id.btn_sure);
        TextView tvTitle = (TextView) rootView.findViewById(R.id.tv_title);
        tvTitle.setText(R.string.select_location_position_title);
        this.adapter = new SelectLocationPositionAdapter(this.datas, getCheckedId(), new SelectLocationPositionAdapter.IOnSelectMapListener() { // from class: com.ubtechinc.cadebot_demo.map.dialog.SelectLocationPositionDialog.1
            @Override // com.ubtechinc.cadebot_demo.map.adapter.SelectLocationPositionAdapter.IOnSelectMapListener
            public void onItemClick(View v, Point itemData, int position) {
                SelectLocationPositionDialog.this.adapter.notifyDataSetChanged();
            }
        });
        this.listView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.listView.setAdapter(this.adapter);
        btnCancel.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.map.dialog.SelectLocationPositionDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SelectLocationPositionDialog.this.dismiss();
            }
        });
        btnOk.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.map.dialog.SelectLocationPositionDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SelectLocationPositionDialog.this.dismiss();
                if (SelectLocationPositionDialog.this.listener != null) {
                    String checkedMapId = SelectLocationPositionDialog.this.adapter.getCheckedMapId();
                    Point selectedPoint = SelectLocationPositionDialog.this.getSelectedPoint(checkedMapId);
                    if (selectedPoint == null) {
                        Toast.makeText(SelectLocationPositionDialog.this.getContext(), "请选择要定位的位置点", 1).show();
                    } else {
                        SelectLocationPositionDialog.this.listener.onSelectItem(selectedPoint, SelectLocationPositionDialog.this.adapter.getCheckedMapId());
                    }
                }
            }
        });
    }

    private String getCheckedId() {
        List<Point> list = this.datas;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (Point item : this.datas) {
            if (item != null && MapElementType.POINT_ANCHOR_POINT.equals(item.getDefaulType())) {
                return item.getExternalId();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Point getSelectedPoint(String pointId) {
        List<Point> list;
        if (TextUtils.isEmpty(pointId) || (list = this.datas) == null || list.isEmpty()) {
            return null;
        }
        for (Point item : this.datas) {
            if (item != null && TextUtils.equals(pointId, item.getExternalId())) {
                return item;
            }
        }
        return null;
    }

    public static SelectLocationPositionDialog show(AppCompatActivity activity, List<Point> mapList, ISelectMapListener listener) {
        SelectLocationPositionDialog dialog = new SelectLocationPositionDialog();
        dialog.datas = mapList;
        dialog.listener = listener;
        dialog.show(activity.getSupportFragmentManager(), "SelectLocationPositionDialog");
        return dialog;
    }
}
