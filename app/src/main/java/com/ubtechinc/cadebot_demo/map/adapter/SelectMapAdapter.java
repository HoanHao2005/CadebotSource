package com.ubtechinc.cadebot_demo.map.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.umap.data.LocalMapData;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class SelectMapAdapter extends RecyclerView.Adapter<VHolder> {
    private String checkMapId;
    List<LocalMapData> datas;
    IOnSelectMapListener listener;

    public interface IOnSelectMapListener {
        void onItemClick(View view, LocalMapData localMapData, int i);
    }

    public SelectMapAdapter(List<LocalMapData> datas, String checkedId, IOnSelectMapListener listener) {
        this.datas = datas;
        this.listener = listener;
        this.checkMapId = checkedId;
    }

    public List<LocalMapData> getDatas() {
        return this.datas;
    }

    public void setDatas(List<LocalMapData> datas) {
        this.datas = datas;
    }

    public String getCheckedMapId() {
        return this.checkMapId;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public VHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new VHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_select_map, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VHolder holder, int position) {
        if (holder == null) {
            return;
        }
        holder.bindData(getItemData(position), position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<LocalMapData> list = this.datas;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    private int getPositionByMapId(String mapId) {
        int count;
        if (TextUtils.isEmpty(mapId) || (count = getItemCount()) < 1) {
            return -1;
        }
        for (int i = 0; i < count; i++) {
            LocalMapData item = this.datas.get(i);
            if (item != null && TextUtils.equals(mapId, item.getMapId())) {
                return i;
            }
        }
        return -1;
    }

    public LocalMapData getItemData(int position) {
        if (position < 0 || position >= getItemCount()) {
            return null;
        }
        return this.datas.get(position);
    }

    public class VHolder extends RecyclerView.ViewHolder {
        ImageView ivChecked;
        TextView tvName;

        public VHolder(View itemView) {
            super(itemView);
            this.ivChecked = (ImageView) itemView.findViewById(R.id.iv_checked);
            this.tvName = (TextView) itemView.findViewById(R.id.tv_name);
        }

        public void bindData(final LocalMapData itemData, final int position) {
            if (itemData == null) {
                return;
            }
            boolean checked = TextUtils.equals(SelectMapAdapter.this.checkMapId, itemData.getMapId());
            this.ivChecked.setImageResource(checked ? R.drawable.ic_radio_checked : R.drawable.ic_radio_uncheck);
            this.tvName.setText(itemData.getMapName());
            if (checked) {
                this.ivChecked.setImageResource(R.drawable.ic_radio_checked);
                TextView textView = this.tvName;
                textView.setTextColor(textView.getContext().getColor(R.color.color_1082FF));
                this.itemView.setOnClickListener(null);
                return;
            }
            this.ivChecked.setImageResource(R.drawable.ic_radio_uncheck);
            TextView textView2 = this.tvName;
            textView2.setTextColor(textView2.getContext().getColor(R.color.text_black));
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.map.adapter.SelectMapAdapter.VHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    String unused = SelectMapAdapter.this.checkMapId;
                    SelectMapAdapter.this.checkMapId = itemData.getMapId();
                    if (SelectMapAdapter.this.listener != null) {
                        SelectMapAdapter.this.listener.onItemClick(v, itemData, position);
                    }
                }
            });
        }
    }
}
