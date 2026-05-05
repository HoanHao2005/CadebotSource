package com.ubtechinc.cadebot_demo.map.dialog;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.map.adapter.SelectMapAdapter;
import com.ubtechinc.cadebot_demo.view.dialog.AutoSizeDialogFragment;
import com.ubtechinc.umap.data.LocalMapData;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SelectMapDialog extends AutoSizeDialogFragment {
    SelectMapAdapter adapter;
    RecyclerView listView;
    ISelectMapListener listener;
    List<LocalMapData> mapList;

    public interface ISelectMapListener {
        void onSelectMap(String str);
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
        tvTitle.setText(R.string.select_map_title);
        this.adapter = new SelectMapAdapter(this.mapList, getCheckedId(), new SelectMapAdapter.IOnSelectMapListener() { // from class: com.ubtechinc.cadebot_demo.map.dialog.SelectMapDialog.1
            @Override // com.ubtechinc.cadebot_demo.map.adapter.SelectMapAdapter.IOnSelectMapListener
            public void onItemClick(View v, LocalMapData itemData, int position) {
                SelectMapDialog.this.adapter.notifyDataSetChanged();
            }
        });
        this.listView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.listView.setAdapter(this.adapter);
        btnCancel.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.map.dialog.SelectMapDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SelectMapDialog.this.dismiss();
            }
        });
        btnOk.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.map.dialog.SelectMapDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SelectMapDialog.this.dismiss();
                if (SelectMapDialog.this.listener != null) {
                    SelectMapDialog.this.listener.onSelectMap(SelectMapDialog.this.adapter.getCheckedMapId());
                }
            }
        });
    }

    private String getCheckedId() {
        List<LocalMapData> list = this.mapList;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (LocalMapData item : this.mapList) {
            if (item != null && item.isUsing()) {
                return item.getMapId();
            }
        }
        return null;
    }

    public static SelectMapDialog show(AppCompatActivity activity, List<LocalMapData> mapList, ISelectMapListener listener) {
        SelectMapDialog dialog = new SelectMapDialog();
        dialog.mapList = mapList;
        dialog.listener = listener;
        dialog.show(activity.getSupportFragmentManager(), "SelectMapDialog");
        return dialog;
    }
}
