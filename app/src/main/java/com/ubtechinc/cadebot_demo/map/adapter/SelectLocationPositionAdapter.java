package com.ubtechinc.cadebot_demo.map.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ubtechinc.cadebot_demo.R;
import com.ubtechinc.cadebot_demo.map.utils.MapDataUtils;
import com.ubtechinc.umap.data.Point;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class SelectLocationPositionAdapter extends RecyclerView.Adapter<VHolder> {
    private String checkMapId;
    List<Point> datas;
    IOnSelectMapListener listener;

    public interface IOnSelectMapListener {
        void onItemClick(View view, Point point, int i);
    }

    public SelectLocationPositionAdapter(List<Point> datas, String checkedId, IOnSelectMapListener listener) {
        this.datas = datas;
        this.listener = listener;
        this.checkMapId = checkedId;
    }

    public List<Point> getDatas() {
        return this.datas;
    }

    public void setDatas(List<Point> datas) {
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
        List<Point> list = this.datas;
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
            Point item = this.datas.get(i);
            if (item != null && TextUtils.equals(mapId, item.getExternalId())) {
                return i;
            }
        }
        return -1;
    }

    public Point getItemData(int position) {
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

        public void bindData(final Point itemData, final int position) {
            if (itemData == null) {
                return;
            }
            boolean checked = TextUtils.equals(SelectLocationPositionAdapter.this.checkMapId, itemData.getExternalId());
            String text = itemData.getName();
            this.tvName.setText(text + "\n类型：" + MapDataUtils.pointTypeName(itemData.getDefaulType()));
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
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.ubtechinc.cadebot_demo.map.adapter.SelectLocationPositionAdapter.VHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    String unused = SelectLocationPositionAdapter.this.checkMapId;
                    SelectLocationPositionAdapter.this.checkMapId = itemData.getExternalId();
                    if (SelectLocationPositionAdapter.this.listener != null) {
                        SelectLocationPositionAdapter.this.listener.onItemClick(v, itemData, position);
                    }
                }
            });
        }
    }
}
